
import Header from "../components/Header.jsx";
import Footer from "../components/Footer.jsx";
import './Register.css';
import { User, Building } from 'lucide-react';
import { useState } from "react";
import { register } from "../services/authService";
import { useNavigate } from "react-router-dom";

function Register() {

    const [selectClient, setSelecClient] = useState(true);
    const [selectOwner, setSelecOwner] = useState(false);
    const [fieldErrors, setFieldErrors] = useState({});

    const [name, setName] = useState('');
    const [lastName, setLastName] = useState('');
    const [email, setEmail] = useState('');
    const [phone, setPhone] = useState('');
    const [password, setPassword] = useState('');
    const [validPassword, setValidPassword] = useState('');

    const [roadType, setRoadType] = useState('');
    const [city, setCity] = useState('');
    const [street, setStreet] = useState('');
    const [number, setNumber] = useState('');
    const [postalCode, setPostalCode] = useState('');

    const [businessName, setBusinessName] = useState('');
    const [nameIban, setNameIban] = useState('');
    const [iban, setIban] = useState('');
    const [nifOrCif, setNifOrCif] = useState('');
    const [ownerType, setOwnerType] = useState('');
    const [ownerPhone, setOwnerPhone] = useState('');
    const [ownerEmail, setOwnerEmail] = useState('');

    const navigate = useNavigate();

    const [error, setError] = useState('');
    const [loading, setLoading] = useState(false);

    const ownerTypes = [
        { label: 'Empresa', value: 'COMPANY' },
        { label: 'Particular', value: 'PARTICULAR' }
    ];

    const roadTypes = [
        { label: 'Calle', value: 'CALLE' },
        { label: 'Avenida', value: 'AVENIDA' },
        { label: 'Plaza', value: 'PLAZA' },
        { label: 'Paseo', value: 'PASEO' },
        { label: 'Carretera', value: 'CARRETERA' },
        { label: 'Camino', value: 'CAMINO' },
        { label: 'Urbanización', value: 'URBANIZACION' },
        { label: 'Polígono', value: 'POLIGONO' }
    ];

    const handleSubmit = async (e) => {

        e.preventDefault();

        setError('');
        setFieldErrors({});

        if (password !== validPassword) {
            setFieldErrors({
                validPassword: 'Las contraseñas no coinciden'
            });
            return;
        }

        // El nombre de empresa solamente es obligatorio para COMPANY.
        if (selectOwner && ownerType === 'COMPANY' && !businessName.trim()) {
            setFieldErrors({
                businessName: 'El nombre de empresa es obligatorio'
            });
            return;
        }

        const userData = {
            email,
            password,
            validPassword,
            name,
            lastName,
            phone,

            address: {
                roadType: roadType || null,
                street,
                number,
                city,
                postalCode
            },

            owner: selectOwner ? {
                businessName: ownerType === 'COMPANY'
                    ? businessName.trim()
                    : null,
                nameIban,
                iban,
                nifOrCif,
                ownerType: ownerType || null,
                phone: ownerPhone,
                email: ownerEmail
            } : null
        };

        try {

            setLoading(true);

            await register(userData);

            navigate('/login');

        } catch (error) {

            setError(error.fieldErrors ? '' : error.message);

            setFieldErrors(error.fieldErrors || {});

        } finally {

            setLoading(false);

        }
    };

    return (
        <div className="register-page">
            <Header />

            <div className="register">

                <section className="header-register">
                    <h1>SportSpot</h1>
                    <h2>Crea una cuenta</h2>
                    <p>Únete a nuestra comunidad deportiva</p>
                </section>

                <form onSubmit={handleSubmit}>

                    <section className="select-type">

                        <h2 className="title">¿Qué tipo de cuenta quieres crear?</h2>

                        <div className="acount-target">

                            <div
                                className="target"
                                onClick={() => {
                                    setSelecClient(true);
                                    setSelecOwner(false);
                                    setFieldErrors({});
                                }}
                            >
                                <User className="icons" />

                                <h2>Cliente</h2>
                                <p>Quiero reservar instalaciones</p>

                                {selectClient && (
                                    <p className="select">Seleccionado</p>
                                )}
                            </div>

                            <div
                                className="target"
                                onClick={() => {
                                    setSelecClient(false);
                                    setSelecOwner(true);
                                    setFieldErrors({});
                                }}
                            >
                                <Building className="icons" />

                                <h2>Propietario</h2>
                                <p>Quiero reservar y publicar instalaciones</p>

                                {selectOwner && (
                                    <p className="select">Seleccionado</p>
                                )}
                            </div>

                        </div>

                    </section>

                    <section className="personal-data">

                        <h2>Datos personales</h2>

                        <div className="input-all-data">

                            <div className="input-field">
                                <label htmlFor="name">Nombre *</label>
                                <input
                                    id="name"
                                    type="text"
                                    placeholder="Nombre"
                                    value={name}
                                    onChange={(e) => setName(e.target.value)}
                                />
                                {fieldErrors.name && (
                                    <p className="field-error">
                                        {fieldErrors.name}
                                    </p>
                                )}
                            </div>

                            <div className="input-field">
                                <label htmlFor="lastName">Apellidos *</label>
                                <input
                                    id="lastName"
                                    type="text"
                                    placeholder="Apellidos"
                                    value={lastName}
                                    onChange={(e) => setLastName(e.target.value)}
                                />

                                {fieldErrors.lastName && (
                                    <p className="field-error">{fieldErrors.lastName}</p>
                                )}
                            </div>

                            <div className="input-field">
                                <label htmlFor="email">Email *</label>
                                <input
                                    id="email"
                                    type="email"
                                    placeholder="Email@email.com"
                                    value={email}
                                    onChange={(e) => setEmail(e.target.value)}
                                />
                                {fieldErrors.email && (
                                    <p className="field-error">{fieldErrors.email}</p>
                                )}
                            </div>

                            <div className="input-field">
                                <label htmlFor="phone">Teléfono *</label>
                                <input
                                    id="phone"
                                    type="tel"
                                    placeholder="Teléfono"
                                    value={phone}
                                    onChange={(e) => setPhone(e.target.value)}
                                />
                                {fieldErrors.phone && (
                                    <p className="field-error">{fieldErrors.phone}</p>
                                )}
                            </div>

                            <div className="input-field">
                                <label htmlFor="password">Contraseña *</label>
                                <input
                                    id="password"
                                    type="password"
                                    placeholder="Contraseña"
                                    value={password}
                                    onChange={(e) => setPassword(e.target.value)}
                                />
                                {fieldErrors.password && (
                                    <p className="field-error">{fieldErrors.password}</p>
                                )}
                            </div>

                            <div className="input-field">
                                <label htmlFor="validPassword">Repetir contraseña *</label>
                                <input
                                    id="validPassword"
                                    type="password"
                                    placeholder="Repetir contraseña"
                                    value={validPassword}
                                    onChange={(e) => setValidPassword(e.target.value)}
                                />
                                {fieldErrors.validPassword && (
                                    <p className="field-error">{fieldErrors.validPassword}</p>
                                )}
                            </div>

                        </div>

                    </section>

                    <section className="address">

                        <h2>Dirección</h2>

                        <div className="input-all-data">

                            <div className="input-field">
                                <label htmlFor="roadType">Tipo de vía *</label>

                                <select
                                    id="roadType"
                                    value={roadType}
                                    onChange={(e) => setRoadType(e.target.value)}
                                >
                                    <option value="">Selecciona un tipo de vía</option>

                                    {roadTypes.map((road) => (
                                        <option key={road.value} value={road.value}>
                                            {road.label}
                                        </option>
                                    ))}
                                </select>
                                {fieldErrors['address.roadType'] && (
                                    <p className="field-error">{fieldErrors['address.roadType']}</p>
                                )}
                            </div>

                            <div className="input-field">
                                <label htmlFor="city">Ciudad *</label>
                                <input
                                    id="city"
                                    type="text"
                                    placeholder="Ciudad"
                                    value={city}
                                    onChange={(e) => setCity(e.target.value)}
                                />
                                {fieldErrors['address.city'] && (
                                    <p className="field-error">{fieldErrors['address.city']}</p>
                                )}
                            </div>

                            <div className="input-field">
                                <label htmlFor="street">Calle *</label>
                                <input
                                    id="street"
                                    type="text"
                                    placeholder="Calle"
                                    value={street}
                                    onChange={(e) => setStreet(e.target.value)}
                                />
                                {fieldErrors['address.street'] && (
                                    <p className="field-error">{fieldErrors['address.street']}</p>
                                )}
                            </div>

                            <div className="input-field">
                                <label htmlFor="number">Número *</label>
                                <input
                                    id="number"
                                    type="text"
                                    placeholder="s/n"
                                    value={number}
                                    onChange={(e) => setNumber(e.target.value)}
                                />
                                {fieldErrors['address.number'] && (
                                    <p className="field-error">{fieldErrors['address.number']}</p>
                                )}
                            </div>

                            <div className="input-field">
                                <label htmlFor="postalCode">Código postal *</label>
                                <input
                                    id="postalCode"
                                    type="text"
                                    placeholder="Código postal"
                                    value={postalCode}
                                    onChange={(e) => setPostalCode(e.target.value)}
                                />
                                {fieldErrors['address.postalCode'] && (
                                    <p className="field-error">{fieldErrors['address.postalCode']}</p>
                                )}
                            </div>

                        </div>

                    </section>

                    {selectOwner && (
                        <section className="owner-data">

                            <h2>Datos del propietario</h2>

                            <div className="input-all-data">

                                <div className="input-field">
                                    <label htmlFor="businessName">
                                        Nombre de empresa {ownerType === 'COMPANY' && '*'}
                                    </label>
                                    <input
                                        id="businessName"
                                        type="text"
                                        placeholder="Nombre empresa"
                                        value={businessName}
                                        onChange={(e) => setBusinessName(e.target.value)}
                                    />
                                    {fieldErrors.businessName && (
                                        <p className="field-error">
                                            {fieldErrors.businessName}
                                        </p>
                                    )}
                                </div>

                                <div className="input-field">
                                    <label htmlFor="nifOrCif">Número de identificación fiscal *</label>
                                    <input
                                        id="nifOrCif"
                                        type="text"
                                        placeholder="NIF/CIF"
                                        value={nifOrCif}
                                        onChange={(e) => setNifOrCif(e.target.value)}
                                    />
                                    {fieldErrors['owner.nifOrCif'] && (
                                        <p className="field-error">{fieldErrors['owner.nifOrCif']}</p>
                                    )}
                                </div>

                                <div className="input-field">
                                    <label htmlFor="nameIban">Nombre del titular de la cuenta bancaria *</label>
                                    <input
                                        id="nameIban"
                                        type="text"
                                        placeholder="Nombre"
                                        value={nameIban}
                                        onChange={(e) => setNameIban(e.target.value)}
                                    />
                                    {fieldErrors['owner.nameIban'] && (
                                        <p className="field-error">{fieldErrors['owner.nameIban']}</p>
                                    )}
                                </div>

                                <div className="input-field">
                                    <label htmlFor="iban">IBAN *</label>
                                    <input
                                        id="iban"
                                        type="text"
                                        placeholder="ES9121000418450200051332"
                                        value={iban}
                                        onChange={(e) => setIban(e.target.value)}
                                    />
                                    {fieldErrors['owner.iban'] && (
                                        <p className="field-error">{fieldErrors['owner.iban']}</p>
                                    )}
                                </div>

                                <div className="input-field">
                                    <label htmlFor="ownerPhone">Teléfono *</label>
                                    <input
                                        id="ownerPhone"
                                        type="tel"
                                        placeholder="Teléfono"
                                        value={ownerPhone}
                                        onChange={(e) => setOwnerPhone(e.target.value)}
                                    />
                                    {fieldErrors['owner.phone'] && (
                                        <p className="field-error">{fieldErrors['owner.phone']}</p>
                                    )}
                                </div>

                                <div className="input-field">
                                    <label htmlFor="ownerEmail">Email *</label>
                                    <input
                                        id="ownerEmail"
                                        type="email"
                                        placeholder="Email@email.com"
                                        value={ownerEmail}
                                        onChange={(e) => setOwnerEmail(e.target.value)}
                                    />
                                    {fieldErrors['owner.email'] && (
                                        <p className="field-error">{fieldErrors['owner.email']}</p>
                                    )}
                                </div>

                                <div className="input-field">
                                    <label htmlFor="ownerType">Tipo de propietario *</label>

                                    <select
                                        id="ownerType"
                                        value={ownerType}
                                        onChange={(e) => {
                                            setOwnerType(e.target.value);
                                            setFieldErrors(prev => ({
                                                ...prev,
                                                businessName: ''
                                            }));
                                        }}
                                    >
                                        <option value="">Selecciona un tipo de propietario</option>

                                        {ownerTypes.map((tp) => (
                                            <option key={tp.value} value={tp.value}>
                                                {tp.label}
                                            </option>
                                        ))}
                                    </select>
                                    {fieldErrors['owner.ownerType'] && (
                                        <p className="field-error">{fieldErrors['owner.ownerType']}</p>
                                    )}
                                </div>

                            </div>

                        </section>
                    )}

                    {error && (
                        <p className="error-message">{error}</p>
                    )}

                    <button
                        type="submit"
                        className="accept-button"
                        disabled={loading}
                    >
                        {loading ? 'Registrando...' : 'Confirmar'}
                    </button>

                </form>

            </div>

            <Footer nombre="SportSpot" />
        </div>
    );
}

export default Register;
