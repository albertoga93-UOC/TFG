
import './CreateFacility.css';
import Header from "../components/Header.jsx";
import Footer from "../components/Footer.jsx";
import { useEffect, useState } from "react";
import { useAuth } from "../context/AuthContext.jsx";
import { createSportFacility } from "../services/bookingService.js";

const initialFacilityData = {
    name: "",
    description: "",
    sportType: "",
    ability: "",
    pricePerHour: "",
    minDuration: "",
    address: {
        street: "",
        number: "",
        roadType: "",
        city: "",
        postalCode: ""
    },
    timeSlots: [
        {
            weekDay: "",
            startHour: "",
            endHour: ""
        }
    ],
    blockTimeSlots: []
};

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
    { value: "SWIMINGPOOL", label: "Natación" }
];

const roadTypes = [
    { value: "CALLE", label: "Calle" },
    { value: "AVENIDA", label: "Avenida" },
    { value: "PLAZA", label: "Plaza" },
    { value: "PASEO", label: "Paseo" },
    { value: "CARRETERA", label: "Carretera" },
    { value: "CAMINO", label: "Camino" },
    { value: "URBANIZACION", label: "Urbanización" },
    { value: "POLIGONO", label: "Polígono" }
];

const weekDays = [
    { value: "MONDAY", label: "Lunes" },
    { value: "TUESDAY", label: "Martes" },
    { value: "WEDNESDAY", label: "Miércoles" },
    { value: "THURSDAY", label: "Jueves" },
    { value: "FRIDAY", label: "Viernes" },
    { value: "SATURDAY", label: "Sábado" },
    { value: "SUNDAY", label: "Domingo" }
];

function CreateFacility() {
    const { token } = useAuth();

    const [facilityData, setFacilityData] = useState(initialFacilityData);
    const [photos, setPhotos] = useState([]);
    const [photoPreviews, setPhotoPreviews] = useState([]);

    const [loading, setLoading] = useState(false);
    const [errors, setErrors] = useState({});
    const [error, setError] = useState("");
    const [success, setSuccess] = useState("");

    useEffect(() => {
        const previews = photos.map(photo => URL.createObjectURL(photo));

        setPhotoPreviews(previews);

        return () => {
            previews.forEach(url => URL.revokeObjectURL(url));
        };
    }, [photos]);

    function clearError(field) {
        setErrors(prev => {
            const updatedErrors = { ...prev };
            delete updatedErrors[field];
            return updatedErrors;
        });
    }

    function clearErrorsByPrefix(prefix) {
        setErrors(prev => {
            const updatedErrors = { ...prev };

            Object.keys(updatedErrors).forEach(field => {
                if (field.startsWith(prefix)) {
                    delete updatedErrors[field];
                }
            });

            return updatedErrors;
        });
    }

    function handleChange(e) {
        const { name, value } = e.target;

        setFacilityData(prev => ({
            ...prev,
            [name]: value
        }));

        clearError(name);
    }

    function handleAddressChange(e) {
        const { name, value } = e.target;

        setFacilityData(prev => ({
            ...prev,
            address: {
                ...prev.address,
                [name]: value
            }
        }));

        clearError(`address.${name}`);
    }

    function handleTimeSlotChange(index, e) {
        const { name, value } = e.target;

        setFacilityData(prev => {
            const updatedTimeSlots = [...prev.timeSlots];

            updatedTimeSlots[index] = {
                ...updatedTimeSlots[index],
                [name]: value
            };

            return {
                ...prev,
                timeSlots: updatedTimeSlots
            };
        });

        clearError(`timeSlots[${index}].${name}`);
    }

    function addTimeSlot() {
        setFacilityData(prev => ({
            ...prev,
            timeSlots: [
                ...prev.timeSlots,
                {
                    weekDay: "",
                    startHour: "",
                    endHour: ""
                }
            ]
        }));
    }

    function removeTimeSlot(index) {
        setFacilityData(prev => ({
            ...prev,
            timeSlots: prev.timeSlots.filter((timeSlot, i) => i !== index)
        }));

        clearErrorsByPrefix("timeSlots[");
    }

    function handleBlockTimeSlotChange(index, e) {
        const { name, value } = e.target;

        setFacilityData(prev => {
            const updatedBlockTimeSlots = [...prev.blockTimeSlots];

            updatedBlockTimeSlots[index] = {
                ...updatedBlockTimeSlots[index],
                [name]: value
            };

            return {
                ...prev,
                blockTimeSlots: updatedBlockTimeSlots
            };
        });

        clearError(`blockTimeSlots[${index}].${name}`);
    }

    function addBlockTimeSlot() {
        setFacilityData(prev => ({
            ...prev,
            blockTimeSlots: [
                ...prev.blockTimeSlots,
                {
                    date: "",
                    startHour: "",
                    endHour: "",
                    cause: ""
                }
            ]
        }));
    }

    function removeBlockTimeSlot(index) {
        setFacilityData(prev => ({
            ...prev,
            blockTimeSlots: prev.blockTimeSlots.filter(
                (blockTimeSlot, i) => i !== index
            )
        }));

        clearErrorsByPrefix("blockTimeSlots[");
    }

    const handlePhotosChange = (e) => {
        const selectedPhotos = Array.from(e.target.files);

        if (photos.length + selectedPhotos.length > 5) {
            setErrors({
                ...errors,
                photos: "Puedes añadir un máximo de 5 fotografías."
            });
            e.target.value = "";
            return;
        }

        setErrors({
            ...errors,
            photos: ""
        });

        setPhotos([...photos, ...selectedPhotos]);

        e.target.value = "";
    };

    async function handleSubmit(e) {
        e.preventDefault();

        setErrors({});
        setError("");
        setSuccess("");

        try {
            setLoading(true);

            const dataToSend = {
                ...facilityData,
                sportType: facilityData.sportType || null,
                ability: facilityData.ability !== ""
                    ? Number(facilityData.ability)
                    : null,
                pricePerHour: facilityData.pricePerHour !== ""
                    ? Number(facilityData.pricePerHour)
                    : null,
                minDuration: facilityData.minDuration !== ""
                    ? Number(facilityData.minDuration)
                    : null,
                address: {
                    ...facilityData.address,
                    roadType: facilityData.address.roadType || null
                },
                timeSlots: facilityData.timeSlots.map(timeSlot => ({
                    ...timeSlot,
                    weekDay: timeSlot.weekDay || null,
                    startHour: timeSlot.startHour
                        ? timeSlot.startHour + ":00"
                        : null,
                    endHour: timeSlot.endHour
                        ? timeSlot.endHour + ":00"
                        : null
                })),
                blockTimeSlots: facilityData.blockTimeSlots.map(blockTimeSlot => ({
                    ...blockTimeSlot,
                    startHour: blockTimeSlot.startHour
                        ? blockTimeSlot.startHour + ":00"
                        : null,
                    endHour: blockTimeSlot.endHour
                        ? blockTimeSlot.endHour + ":00"
                        : null
                }))
            };

            await createSportFacility(dataToSend, photos, token);

            setSuccess("La instalación se ha creado correctamente.");

        } catch (error) {
            if (
                error.validationErrors &&
                typeof error.validationErrors === "object"
            ) {
                setErrors(error.validationErrors);
            } else {
                setError(
                    typeof error.validationErrors === "string"
                        ? error.validationErrors
                        : error.message
                );
            }
        } finally {
            setLoading(false);
        }
    }

    return (
        <>
            <Header />

            <main className="create-facility-page">
                <div className="create-facility-header">
                    <h1>Nueva instalación deportiva</h1>
                    <p>Completa los datos para publicar tu instalación en SportSpot.</p>
                </div>

                <form className="create-facility-form" onSubmit={handleSubmit}>

                    <section className="facility-form-section">
                        <h2>Información de la instalación</h2>

                        <div className="facility-form-group">
                            <label htmlFor="name">Nombre de la instalación</label>
                            <input
                                type="text"
                                id="name"
                                name="name"
                                value={facilityData.name}
                                onChange={handleChange}
                            />
                            {errors.name && (
                                <p className="create-facility-error">{errors.name}</p>
                            )}
                        </div>

                        <div className="facility-form-group">
                            <label htmlFor="description">Descripción</label>
                            <textarea
                                id="description"
                                name="description"
                                value={facilityData.description}
                                onChange={handleChange}
                                rows="4"
                            />
                        </div>

                        <div className="facility-form-row">
                            <div className="facility-form-group">
                                <label htmlFor="sportType">Deporte</label>
                                <select
                                    id="sportType"
                                    name="sportType"
                                    value={facilityData.sportType}
                                    onChange={handleChange}
                                >
                                    <option value="">Selecciona un deporte</option>
                                    {sportTypes.map(sport => (
                                        <option key={sport.value} value={sport.value}>
                                            {sport.label}
                                        </option>
                                    ))}
                                </select>
                                {errors.sportType && (
                                    <p className="create-facility-error">{errors.sportType}</p>
                                )}
                            </div>

                            <div className="facility-form-group">
                                <label htmlFor="ability">Capacidad</label>
                                <input
                                    type="number"
                                    id="ability"
                                    name="ability"
                                    value={facilityData.ability}
                                    onChange={handleChange}
                                />
                                {errors.ability && (
                                    <p className="create-facility-error">{errors.ability}</p>
                                )}
                            </div>
                        </div>

                        <div className="facility-form-row">
                            <div className="facility-form-group">
                                <label htmlFor="pricePerHour">Precio por hora (€)</label>
                                <input
                                    type="number"
                                    id="pricePerHour"
                                    name="pricePerHour"
                                    step="0.01"
                                    value={facilityData.pricePerHour}
                                    onChange={handleChange}
                                />
                                {errors.pricePerHour && (
                                    <p className="create-facility-error">{errors.pricePerHour}</p>
                                )}
                            </div>

                            <div className="facility-form-group">
                                <label htmlFor="minDuration">Duración mínima (minutos)</label>
                                <input
                                    type="number"
                                    id="minDuration"
                                    name="minDuration"
                                    value={facilityData.minDuration}
                                    onChange={handleChange}
                                />
                                {errors.minDuration && (
                                    <p className="create-facility-error">{errors.minDuration}</p>
                                )}
                            </div>
                        </div>
                    </section>

                    <section className="facility-form-section">
                        <h2>Dirección</h2>

                        <div className="facility-form-row">
                            <div className="facility-form-group">
                                <label htmlFor="roadType">Tipo de vía</label>
                                <select
                                    id="roadType"
                                    name="roadType"
                                    value={facilityData.address.roadType}
                                    onChange={handleAddressChange}
                                >
                                    <option value="">Selecciona el tipo de vía</option>
                                    {roadTypes.map(road => (
                                        <option key={road.value} value={road.value}>
                                            {road.label}
                                        </option>
                                    ))}
                                </select>
                                {errors["address.roadType"] && (
                                    <p className="create-facility-error">
                                        {errors["address.roadType"]}
                                    </p>
                                )}
                            </div>

                            <div className="facility-form-group">
                                <label htmlFor="street">Calle</label>
                                <input
                                    type="text"
                                    id="street"
                                    name="street"
                                    value={facilityData.address.street}
                                    onChange={handleAddressChange}
                                />
                                {errors["address.street"] && (
                                    <p className="create-facility-error">
                                        {errors["address.street"]}
                                    </p>
                                )}
                            </div>
                        </div>

                        <div className="facility-form-row">
                            <div className="facility-form-group">
                                <label htmlFor="number">Número</label>
                                <input
                                    type="text"
                                    id="number"
                                    name="number"
                                    value={facilityData.address.number}
                                    onChange={handleAddressChange}
                                    placeholder="Ej. 12 o s/n"
                                />
                                {errors["address.number"] && (
                                    <p className="create-facility-error">
                                        {errors["address.number"]}
                                    </p>
                                )}
                            </div>

                            <div className="facility-form-group">
                                <label htmlFor="postalCode">Código postal</label>
                                <input
                                    type="text"
                                    id="postalCode"
                                    name="postalCode"
                                    value={facilityData.address.postalCode}
                                    onChange={handleAddressChange}
                                />
                                {errors["address.postalCode"] && (
                                    <p className="create-facility-error">
                                        {errors["address.postalCode"]}
                                    </p>
                                )}
                            </div>
                        </div>

                        <div className="facility-form-group">
                            <label htmlFor="city">Ciudad</label>
                            <input
                                type="text"
                                id="city"
                                name="city"
                                value={facilityData.address.city}
                                onChange={handleAddressChange}
                            />
                            {errors["address.city"] && (
                                <p className="create-facility-error">
                                    {errors["address.city"]}
                                </p>
                            )}
                        </div>
                    </section>

                    <section className="facility-form-section">
                        <h2>Fotografías</h2>
                        <p className="facility-form-description">
                            Puedes añadir un máximo de 5 fotografías.
                        </p>

                        <div className="facility-form-group">
                            <label htmlFor="photos">Seleccionar fotografías</label>
                            <input
                                type="file"
                                id="photos"
                                accept="image/*"
                                multiple
                                onChange={handlePhotosChange}
                            />
                            {errors.photos && (
                                <p className="create-facility-error">{errors.photos}</p>
                            )}
                        </div>

                        {photoPreviews.length > 0 && (
                            <div className="facility-photo-previews">
                                {photoPreviews.map((preview, index) => (
                                    <div className="facility-photo-preview" key={preview}>
                                        <img src={preview} alt={`Fotografía ${index + 1}`} />
                                    </div>
                                ))}
                            </div>
                        )}
                    </section>

                    <section className="facility-form-section">
                        <h2>Horarios de apertura</h2>
                        <p className="facility-form-description">
                            Añade las franjas horarias en las que estará disponible la instalación.
                        </p>

                        {errors.timeSlots && (
                            <p className="create-facility-error">{errors.timeSlots}</p>
                        )}

                        {facilityData.timeSlots.map((timeSlot, index) => (
                            <div className="facility-time-slot" key={index}>
                                <div className="facility-form-group">
                                    <label>Día de la semana</label>
                                    <select
                                        name="weekDay"
                                        value={timeSlot.weekDay}
                                        onChange={(e) => handleTimeSlotChange(index, e)}
                                    >
                                        <option value="">Selecciona un día</option>
                                        {weekDays.map(day => (
                                            <option key={day.value} value={day.value}>
                                                {day.label}
                                            </option>
                                        ))}
                                    </select>
                                    {errors[`timeSlots[${index}].weekDay`] && (
                                        <p className="create-facility-error">
                                            {errors[`timeSlots[${index}].weekDay`]}
                                        </p>
                                    )}
                                </div>

                                <div className="facility-form-group">
                                    <label>Desde</label>
                                    <input
                                        type="time"
                                        name="startHour"
                                        value={timeSlot.startHour}
                                        onChange={(e) => handleTimeSlotChange(index, e)}
                                    />
                                    {errors[`timeSlots[${index}].startHour`] && (
                                        <p className="create-facility-error">
                                            {errors[`timeSlots[${index}].startHour`]}
                                        </p>
                                    )}
                                </div>

                                <div className="facility-form-group">
                                    <label>Hasta</label>
                                    <input
                                        type="time"
                                        name="endHour"
                                        value={timeSlot.endHour}
                                        onChange={(e) => handleTimeSlotChange(index, e)}
                                    />
                                    {errors[`timeSlots[${index}].endHour`] && (
                                        <p className="create-facility-error">
                                            {errors[`timeSlots[${index}].endHour`]}
                                        </p>
                                    )}
                                </div>

                                {facilityData.timeSlots.length > 1 && (
                                    <button
                                        type="button"
                                        className="remove-facility-slot-button"
                                        onClick={() => removeTimeSlot(index)}
                                    >
                                        Eliminar horario
                                    </button>
                                )}
                            </div>
                        ))}

                        <button
                            type="button"
                            className="add-facility-slot-button"
                            onClick={addTimeSlot}
                        >
                            Añadir horario
                        </button>
                    </section>

                    <section className="facility-form-section">
                        <h2>Bloqueos de horarios</h2>
                        <p className="facility-form-description">
                            Este apartado es opcional. Puedes indicar días u horas en los que la instalación no estará disponible.
                        </p>

                        {facilityData.blockTimeSlots.map((blockTimeSlot, index) => (
                            <div className="facility-block-slot" key={index}>
                                <div className="facility-form-group">
                                    <label>Fecha</label>
                                    <input
                                        type="date"
                                        name="date"
                                        value={blockTimeSlot.date}
                                        onChange={(e) => handleBlockTimeSlotChange(index, e)}
                                    />
                                    {errors[`blockTimeSlots[${index}].date`] && (
                                        <p className="create-facility-error">
                                            {errors[`blockTimeSlots[${index}].date`]}
                                        </p>
                                    )}
                                </div>

                                <div className="facility-form-group">
                                    <label>Desde</label>
                                    <input
                                        type="time"
                                        name="startHour"
                                        value={blockTimeSlot.startHour}
                                        onChange={(e) => handleBlockTimeSlotChange(index, e)}
                                    />
                                    {errors[`blockTimeSlots[${index}].startHour`] && (
                                        <p className="create-facility-error">
                                            {errors[`blockTimeSlots[${index}].startHour`]}
                                        </p>
                                    )}
                                </div>

                                <div className="facility-form-group">
                                    <label>Hasta</label>
                                    <input
                                        type="time"
                                        name="endHour"
                                        value={blockTimeSlot.endHour}
                                        onChange={(e) => handleBlockTimeSlotChange(index, e)}
                                    />
                                    {errors[`blockTimeSlots[${index}].endHour`] && (
                                        <p className="create-facility-error">
                                            {errors[`blockTimeSlots[${index}].endHour`]}
                                        </p>
                                    )}
                                </div>

                                <div className="facility-form-group">
                                    <label>Motivo</label>
                                    <input
                                        type="text"
                                        name="cause"
                                        value={blockTimeSlot.cause}
                                        onChange={(e) => handleBlockTimeSlotChange(index, e)}
                                        placeholder="Ej. Mantenimiento"
                                    />
                                </div>

                                <button
                                    type="button"
                                    className="remove-facility-slot-button"
                                    onClick={() => removeBlockTimeSlot(index)}
                                >
                                    Eliminar bloqueo
                                </button>
                            </div>
                        ))}

                        <button
                            type="button"
                            className="add-facility-slot-button"
                            onClick={addBlockTimeSlot}
                        >
                            Añadir bloqueo
                        </button>
                    </section>

                    {error && (
                        <p className="create-facility-error">{error}</p>
                    )}

                    {success && (
                        <p className="create-facility-success">{success}</p>
                    )}

                    <div className="create-facility-actions">
                        <button
                            type="submit"
                            className="create-facility-button"
                            disabled={loading}
                        >
                            {loading ? "Creando instalación..." : "Crear instalación"}
                        </button>
                    </div>
                </form>
            </main>

            <Footer />
        </>
    );
}

export default CreateFacility;
