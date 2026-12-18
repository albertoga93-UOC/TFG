
import { useEffect, useState } from "react";
import { useParams, useNavigate } from "react-router-dom";
import Header from "../components/Header";
import Footer from "../components/Footer";
import { useAuth } from "../context/AuthContext";
import { getFacilityById, updateSportFacility, getBlockSlots, createBlockSlot, deleteBlockSlot,} from "../services/bookingService";
import "./CreateFacility.css";

function EditFacility() {

    const sportTypes = [
        { value: "PADEL", label: "Pádel" },
        { value: "TENNIS", label: "Tenis" },
        { value: "FOOTBALL7", label: "Fútbol 7" },
        { value: "FOOTBALL11", label: "Fútbol 11" },
        { value: "FUTSAL", label: "Fútbol sala" },
        { value: "BASKETBALL", label: "Baloncesto" },
        { value: "VOLLEYBALL", label: "Voleibol" },
        { value: "BADMINTON", label: "Bádminton" },
        { value: "SQUASH", label: "Squash" },
        { value: "CLIMBING", label: "Escalada" },
        { value: "SWIMINGPOOL", label: "Piscina" }];

    const roadTypes = [
        { value: "CALLE", label: "Calle" },
        { value: "AVENIDA", label: "Avenida" },
        { value: "PLAZA", label: "Plaza" },
        { value: "PASEO", label: "Paseo" },
        { value: "CARRETERA", label: "Carretera" },
        { value: "CAMINO", label: "Camino" },
        { value: "URBANIZACION", label: "Urbanización" },
        { value: "POLIGONO", label: "Polígono" }];

    const [loading, setLoading] = useState(true);
    const [saving, setSaving] = useState(false);
    const [error, setError] = useState("");
    const [success, setSuccess] = useState("");
    const { id } = useParams();
    const navigate = useNavigate();
    const { token } = useAuth();


    const [facilityData, setFacilityData] = useState({
        name: "",
        description: "",
        sportType: "",
        ability: "",
        pricePerHour: "",
        address: {
            street: "",
            number: "",
            roadType: "",
            city: "",
            postalCode: ""
        }
    });

    const [originalAddress, setOriginalAddress] = useState({
        street: "",
        number: "",
        roadType: "",
        city: "",
        postalCode: ""
    });

    const [currentPhotos, setCurrentPhotos] = useState([]);
    const [photos, setPhotos] = useState([]);
    const [blockSlots, setBlockSlots] = useState([]);

    const [blockData, setBlockData] = useState({
        date: "",
        startHour: "",
        endHour: "",
        cause: ""
    });

    useEffect(() => {

        const loadFacility = async () => {

            try {

                setLoading(true);
                setError("");

                const facility = await getFacilityById(id);

                const address = {
                    street: facility.address?.street || "",
                    number: facility.address?.number || "",
                    roadType: facility.address?.roadType || "",
                    city: facility.address?.city || "",
                    postalCode: facility.address?.postalCode || ""
                };

                setFacilityData({
                    name: facility.name || "",
                    description: facility.description || "",
                    sportType: facility.sportType || "",
                    ability: facility.ability || "",
                    pricePerHour: facility.pricePerHour || "",
                    address: address
                });

                setOriginalAddress(address);

                const photosList = [...(facility.sportFacilityPhotos || [])];

                photosList.sort((a, b) => a.sortOrder - b.sortOrder);

                setCurrentPhotos(photosList);

                const blocks = await getBlockSlots(id, token);

                setBlockSlots(blocks);

            } catch (error) {

                setError(error.message || "No se han podido cargar los datos de la instalación");

            } finally {

                setLoading(false);

            }
        };

        if (token) {
            loadFacility();
        }

    }, [id, token]);

    const handleChange = (e) => {

        const { name, value } = e.target;

        setFacilityData({
            ...facilityData,
            [name]: value
        });
    };

    const handleAddressChange = (e) => {

        const { name, value } = e.target;

        setFacilityData({
            ...facilityData,
            address: {
                ...facilityData.address,
                [name]: value
            }
        });
    };

    const handlePhotoChange = (e) => {

        const selectedPhotos = Array.from(e.target.files);

        if (selectedPhotos.length > 5) {

            setError("Solo puedes seleccionar un máximo de 5 fotografías");
            setPhotos([]);
            e.target.value = "";
            return;
        }

        setError("");
        setPhotos(selectedPhotos);
    };

    const handleSubmit = async (e) => {

        e.preventDefault();

        try {

            setSaving(true);
            setError("");
            setSuccess("");

            const addressChanged =
                facilityData.address.street !== originalAddress.street ||
                facilityData.address.number !== originalAddress.number ||
                facilityData.address.roadType !== originalAddress.roadType ||
                facilityData.address.city !== originalAddress.city ||
                facilityData.address.postalCode !== originalAddress.postalCode;

            const updatedData = {
                name: facilityData.name,
                description: facilityData.description,
                sportType: facilityData.sportType,
                ability: Number(facilityData.ability),
                pricePerHour: Number(facilityData.pricePerHour),
                address: addressChanged ? facilityData.address : null
            };

            await updateSportFacility(id, updatedData, photos, token);

            setSuccess("La instalación se ha actualizado correctamente");

            if (photos.length > 0) {

                const updatedFacility = await getFacilityById(id);

                const photosList = [...(updatedFacility.sportFacilityPhotos || [])];

                photosList.sort((a, b) => a.sortOrder - b.sortOrder);

                setCurrentPhotos(photosList);
                setPhotos([]);
            }

            if (addressChanged) {
                setOriginalAddress({ ...facilityData.address });
            }

        } catch (error) {

            setError(error.message || "No se ha podido actualizar la instalación");

        } finally {

            setSaving(false);

        }
    };

    const handleBlockChange = (e) => {

        const { name, value } = e.target;

        setBlockData({
            ...blockData,
            [name]: value
        });
    };

    const handleCreateBlock = async (e) => {

        e.preventDefault();

        try {

            setError("");
            setSuccess("");

            const newBlock = {
                date: blockData.date,
                startHour: blockData.startHour + ":00",
                endHour: blockData.endHour + ":00",
                cause: blockData.cause
            };

            await createBlockSlot(id, newBlock, token);

            const updatedBlocks = await getBlockSlots(id, token);

            setBlockSlots(updatedBlocks);

            setBlockData({
                date: "",
                startHour: "",
                endHour: "",
                cause: ""
            });

            setSuccess("El bloqueo temporal se ha creado correctamente");

        } catch (error) {

            setError(error.message || "No se ha podido crear el bloqueo");

        }
    };

    const handleDeleteBlock = async (blockId) => {

        try {

            setError("");
            setSuccess("");

            await deleteBlockSlot(id, blockId, token);

            const updatedBlocks = await getBlockSlots(id, token);

            setBlockSlots(updatedBlocks);

            setSuccess("El bloqueo se ha eliminado correctamente");

        } catch (error) {

            setError(error.message || "No se ha podido eliminar el bloqueo");

        }
    };


    if (loading) {
        return (
            <>
                <Header />
                <main className="create-facility-page">
                    <p>Cargando instalación...</p>
                </main>
                <Footer />
            </>
        );
    }


    return (
        <>
            <Header />

            <main className="create-facility-page">

                <div className="create-facility-header">
                    <h1>Editar instalación</h1>
                    <p>Modifica los datos de tu instalación deportiva y gestiona sus bloqueos temporales.</p>
                </div>

                <form className="create-facility-form" onSubmit={handleSubmit}>

                    <section className="facility-form-section">

                        <h2>Información de la instalación</h2>

                        <div className="facility-form-group">
                            <label>Nombre de la instalación</label>
                            <input
                                type="text"
                                name="name"
                                value={facilityData.name}
                                onChange={handleChange}
                                required
                            />
                        </div>

                        <div className="facility-form-group">
                            <label>Descripción</label>
                            <textarea
                                name="description"
                                value={facilityData.description}
                                onChange={handleChange}
                                rows="4"
                            />
                        </div>

                        <div className="facility-form-row">

                            <div className="facility-form-group">
                                <label>Tipo de deporte</label>
                                <select
                                    name="sportType"
                                    value={facilityData.sportType}
                                    onChange={handleChange}
                                    required
                                >
                                    <option value="">Selecciona un deporte</option>

                                    {sportTypes.map((sport) => (
                                        <option key={sport.value} value={sport.value}>
                                            {sport.label}
                                        </option>
                                    ))}
                                </select>
                            </div>

                            <div className="facility-form-group">
                                <label>Capacidad</label>
                                <input
                                    type="number"
                                    name="ability"
                                    min="1"
                                    value={facilityData.ability}
                                    onChange={handleChange}
                                    required
                                />
                            </div>

                        </div>

                        <div className="facility-form-group">
                            <label>Precio por hora (€)</label>
                            <input
                                type="number"
                                name="pricePerHour"
                                min="0"
                                step="0.01"
                                value={facilityData.pricePerHour}
                                onChange={handleChange}
                                required
                            />
                        </div>

                    </section>
                    <section className="facility-form-section">

                        <h2>Dirección</h2>

                        <div className="facility-form-row">

                            <div className="facility-form-group">
                                <label>Tipo de vía</label>
                                <select
                                    name="roadType"
                                    value={facilityData.address.roadType}
                                    onChange={handleAddressChange}
                                >
                                    <option value="">Selecciona un tipo de vía</option>

                                    {roadTypes.map((road) => (
                                        <option key={road.value} value={road.value}>
                                            {road.label}
                                        </option>
                                    ))}
                                </select>
                            </div>

                            <div className="facility-form-group">
                                <label>Nombre de la vía</label>
                                <input
                                    type="text"
                                    name="street"
                                    value={facilityData.address.street}
                                    onChange={handleAddressChange}
                                />
                            </div>

                        </div>

                        <div className="facility-form-row">

                            <div className="facility-form-group">
                                <label>Número</label>
                                <input
                                    type="text"
                                    name="number"
                                    value={facilityData.address.number}
                                    onChange={handleAddressChange}
                                />
                            </div>

                            <div className="facility-form-group">
                                <label>Ciudad</label>
                                <input
                                    type="text"
                                    name="city"
                                    value={facilityData.address.city}
                                    onChange={handleAddressChange}
                                />
                            </div>

                        </div>

                        <div className="facility-form-group">
                            <label>Código postal</label>
                            <input
                                type="text"
                                name="postalCode"
                                value={facilityData.address.postalCode}
                                onChange={handleAddressChange}
                            />
                        </div>

                    </section>
                    <section className="facility-form-section">

                        <h2>Fotografías</h2>

                        <p className="facility-form-description">
                            Fotografías actuales de la instalación:
                        </p>

                        <div className="facility-photo-previews">

                            {currentPhotos.map((photo, index) => (
                                <div className="facility-photo-preview" key={index}>
                                    <img
                                        src={photo.url}
                                        alt="Fotografía de la instalación"
                                    />
                                </div>
                            ))}

                        </div>

                        <div className="facility-form-group">

                            <label>Seleccionar nuevas fotografías</label>

                            <input
                                type="file"
                                accept="image/*"
                                multiple
                                onChange={handlePhotoChange}
                            />

                        </div>

                        <p className="facility-form-description">
                            {photos.length > 0
                                ? `Has seleccionado ${photos.length} fotografía(s). Al guardar, sustituirán todas las fotografías actuales.`
                                : "Si no seleccionas nuevas fotografías, se conservarán las actuales. Si seleccionas nuevas, sustituirán todas las anteriores."}
                        </p>

                        {photos.length > 0 && (
                            <ul>
                                {photos.map((photo, index) => (
                                    <li key={index}>{photo.name}</li>
                                ))}
                            </ul>
                        )}

                    </section>


                    {error && (
                        <p className="create-facility-error">
                            {error}
                        </p>
                    )}

                    {success && (
                        <p className="create-facility-success">
                            {success}
                        </p>
                    )}

                    <div className="create-facility-actions">

                        <button
                            type="submit"
                            className="create-facility-button"
                            disabled={saving}
                        >
                            {saving ? "Guardando..." : "Guardar cambios"}
                        </button>

                    </div>

                </form>
                <section className="facility-form-section" style={{ marginTop: "25px" }}>

                    <h2>Bloqueos temporales</h2>

                    <p className="facility-form-description">
                        Puedes bloquear determinados horarios para impedir que otros usuarios reserven la instalación.
                    </p>

                    <form onSubmit={handleCreateBlock}>

                        <div className="facility-block-slot">

                            <div className="facility-form-group">
                                <label>Fecha</label>
                                <input
                                    type="date"
                                    name="date"
                                    value={blockData.date}
                                    onChange={handleBlockChange}
                                    min={new Date().toISOString().split("T")[0]}
                                    required
                                />
                            </div>

                            <div className="facility-form-group">
                                <label>Hora de inicio</label>
                                <input
                                    type="time"
                                    name="startHour"
                                    value={blockData.startHour}
                                    onChange={handleBlockChange}
                                    required
                                />
                            </div>

                            <div className="facility-form-group">
                                <label>Hora de fin</label>
                                <input
                                    type="time"
                                    name="endHour"
                                    value={blockData.endHour}
                                    onChange={handleBlockChange}
                                    required
                                />
                            </div>

                            <div className="facility-form-group">
                                <label>Motivo</label>
                                <input
                                    type="text"
                                    name="cause"
                                    value={blockData.cause}
                                    onChange={handleBlockChange}
                                    placeholder="Ej. Mantenimiento"
                                    required
                                />
                            </div>

                            <button
                                type="submit"
                                className="add-facility-slot-button"
                            >
                                Añadir bloqueo
                            </button>

                        </div>

                    </form>


                    <h2>Bloqueos existentes</h2>

                    {blockSlots.length === 0 ? (

                        <p className="facility-form-description">
                            No hay bloqueos temporales registrados.
                        </p>

                    ) : (

                        blockSlots.map((block) => (

                            <div className="facility-block-slot" key={block.id}>

                                <div className="facility-form-group">
                                    <label>Fecha</label>
                                    <span>{block.date}</span>
                                </div>

                                <div className="facility-form-group">
                                    <label>Desde</label>
                                    <span>{block.startHour.substring(0, 5)}</span>
                                </div>

                                <div className="facility-form-group">
                                    <label>Hasta</label>
                                    <span>{block.endHour.substring(0, 5)}</span>
                                </div>

                                <div className="facility-form-group">
                                    <label>Motivo</label>
                                    <span>{block.cause}</span>
                                </div>

                                <button
                                    type="button"
                                    className="remove-facility-slot-button"
                                    onClick={() => handleDeleteBlock(block.id)}
                                >
                                    Eliminar
                                </button>

                            </div>

                        ))

                    )}

                </section>

                <div className="create-facility-actions" style={{ marginTop: "25px" }}>

                    <button
                        type="button"
                        className="add-facility-slot-button"
                        onClick={() => navigate("/my-facilities")}
                    >
                        Volver a mis instalaciones
                    </button>

                </div>

            </main>

            <Footer />
        </>
    );
}

export default EditFacility;
