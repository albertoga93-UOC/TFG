import './Profile.css'
import Header from '../components/Header'
import Footer from '../components/Footer'
import { useAuth } from '../context/AuthContext'
import { useState } from 'react'
import { useNavigate } from 'react-router-dom'
import { deleteProfile, updateProfile,  updatePassword } from '../services/userService.js'

function Profile() {

    const { user, token, loading, logout } = useAuth()
    const navigate = useNavigate()
    const [deleting, setDeleting] = useState(false)
    const [error, setError] = useState("")
    const [isEditing, setIsEditing] = useState(false)
    const [showOwnerForm, setShowOwnerForm] = useState(false)
    const [formData, setFormData] = useState({})
    const [passwordData, setPasswordData] = useState({currentPassword: '', password: '', validPassword: ''})
    const [changingPassword, setChangingPassword] = useState(false)
    const [passwordSuccess, setPasswordSuccess] = useState('')

    const handleEdit = () => {

        setFormData({
            name: user.name || '',
            lastName: user.lastName || '',
            email: user.email || '',
            phone: user.phone || '',

            address: {
                roadType: user.address?.roadType
                    ? user.address.roadType.toUpperCase()
                    : '',
                street: user.address?.street || '',
                number: user.address?.number || '',
                city: user.address?.city || '',
                postalCode: user.address?.postalCode || ''
            },

            owner: {
                ownerType: user.owner?.ownerType === 'Empresa'
                    ? 'COMPANY'
                    : user.owner?.ownerType === 'Particular'
                        ? 'PARTICULAR'
                        : '',
                nifOrCif: user.owner?.nifOrCif || '',
                businessName: user.owner?.businessName || '',
                phone: user.owner?.phone || '',
                email: user.owner?.email || '',
                iban: user.owner?.iban || '',
                nameIban: user.owner?.name || ''
            }
        })

        setIsEditing(true)
    }

    const handleCancel = () => {
        setIsEditing(false)
        setShowOwnerForm(false)
        setFormData({})
    }

    const handleChange = (e) => {
        const { name, value } = e.target

        setFormData({
            ...formData,
            [name]: value
        })
    }

    const handleAddressChange = (e) => {
        const { name, value } = e.target

        setFormData({
            ...formData,
            address: {
                ...formData.address,
                [name]: value
            }
        })
    }

    const handleOwnerChange = (e) => {
        const { name, value } = e.target

        setFormData({
            ...formData,
            owner: {
                ...formData.owner,
                [name]: value
            }
        })
    }

    const handleUpgradeAccount = () => {

        setFormData({
            name: user.name || '',
            lastName: user.lastName || '',
            email: user.email || '',
            phone: user.phone || '',

            address: {
                roadType: user.address?.roadType
                    ? user.address.roadType.toUpperCase()
                    : '',
                street: user.address?.street || '',
                number: user.address?.number || '',
                city: user.address?.city || '',
                postalCode: user.address?.postalCode || ''
            },

            owner: {
                ownerType: '',
                nifOrCif: '',
                businessName: '',
                phone: '',
                email: '',
                iban: '',
                nameIban: ''
            }
        })

        setShowOwnerForm(true)
        setIsEditing(true)
    }

    const handleDeleteProfile = async () => {

        const confirmDelete = window.confirm(
            "¿Estás seguro de que quieres eliminar tu cuenta? Esta acción no se puede deshacer."
        )

        if (!confirmDelete) {
            return
        }

        try {
            setDeleting(true)
            setError("")

            await deleteProfile(token)

            logout()
            navigate("/")

        } catch (error) {
            setError(error.message)
        } finally {
            setDeleting(false)
        }
    }

    const handleSave = async () => {
        try {
            setError("")

            const dataToSend = {
                name: formData.name,
                lastName: formData.lastName,
                email: formData.email,
                phone: formData.phone,
                address: {
                    ...formData.address,
                    roadType: formData.address.roadType.toUpperCase()
                }
            }

            if (showOwnerForm) {
                dataToSend.owner = {
                    ownerType: formData.owner.ownerType,
                    nifOrCif: formData.owner.nifOrCif,
                    businessName: formData.owner.businessName,
                    phone: formData.owner.phone,
                    email: formData.owner.email,
                    iban: formData.owner.iban,
                    name: formData.owner.nameIban
                }
            }

            await updateProfile(dataToSend, token)

            setIsEditing(false)
            setShowOwnerForm(false)
            window.location.reload()

        } catch (error) {
            setError(error.message)
        }
    }

    const handlePasswordChange = (e) => {
        const { name, value } = e.target

        setPasswordData({
            ...passwordData,
            [name]: value
        })
    }

    const handleChangePassword = async () => {
        try {
            setError('')
            setPasswordSuccess('')

            if (passwordData.password !== passwordData.validPassword) {
                setError('Las nuevas contraseñas no coinciden')
                return
            }

            setChangingPassword(true)

            await updatePassword(passwordData, token)

            setPasswordData({
                currentPassword: '',
                password: '',
                validPassword: ''
            })

            setPasswordSuccess('La contraseña se ha actualizado correctamente')

        } catch (error) {
            setError(error.message)
        } finally {
            setChangingPassword(false)
        }
    }

    if (loading) {
        return <p>Cargando perfil...</p>
    }

    if (!user) {
        return <p>No se han podido recuperar los datos del usuario.</p>
    }

    return (

        <div className="profile-page">

            <Header />

            <main className="profile-container">

                <div className="profile-heading">

                    <h1>Mi perfil</h1>

                    <p>Consulta y gestiona tus datos personales.</p>

                    {!isEditing ? (

                        <div className="profile-actions">

                            <button onClick={handleEdit}>
                                Editar perfil
                            </button>

                            <button
                                onClick={handleDeleteProfile}
                                disabled={deleting}
                            >
                                {deleting ? "Eliminando..." : "Eliminar perfil"}
                            </button>

                            {user.rol === 'CUSTOMER' && (
                                <button onClick={handleUpgradeAccount}>
                                    Ampliar cuenta a propietario
                                </button>
                            )}

                        </div>

                    ) : (

                        <div className="profile-actions">

                            <button onClick={handleCancel}>
                                Cancelar
                            </button>

                            <button onClick={handleSave}>
                                Guardar cambios
                            </button>

                        </div>

                    )}

                </div>

                <section className="profile-section">

                    <h2>Datos personales</h2>

                    <div className="profile-grid">

                        <div className="profile-field">

                            <span>Nombre</span>

                            {isEditing ? (
                                <input
                                    type="text"
                                    name="name"
                                    value={formData.name}
                                    onChange={handleChange}
                                />
                            ) : (
                                <p>{user.name}</p>
                            )}

                        </div>

                        <div className="profile-field">

                            <span>Apellidos</span>

                            {isEditing ? (
                                <input
                                    type="text"
                                    name="lastName"
                                    value={formData.lastName}
                                    onChange={handleChange}
                                />
                            ) : (
                                <p>{user.lastName}</p>
                            )}

                        </div>

                        <div className="profile-field">

                            <span>Correo electrónico</span>

                            {isEditing ? (
                                <input
                                    type="email"
                                    name="email"
                                    value={formData.email}
                                    onChange={handleChange}
                                />
                            ) : (
                                <p>{user.email}</p>
                            )}

                        </div>

                        <div className="profile-field">

                            <span>Teléfono</span>

                            {isEditing ? (
                                <input
                                    type="tel"
                                    name="phone"
                                    value={formData.phone}
                                    onChange={handleChange}
                                />
                            ) : (
                                <p>{user.phone}</p>
                            )}

                        </div>

                        <div className="profile-field">

                            <span>Fecha de registro</span>

                            <p>{user.registrationDate}</p>

                        </div>

                    </div>

                </section>

                <section className="profile-section">

                    <h2>Dirección</h2>

                    <div className="profile-grid">


                        <div className="profile-field">

                            <span>Tipo de vía</span>

                            {isEditing ? (
                                <select
                                    name="roadType"
                                    value={formData.address.roadType}
                                    onChange={handleAddressChange}
                                >
                                    <option value="">Selecciona el tipo de vía</option>
                                    <option value="CALLE">Calle</option>
                                    <option value="AVENIDA">Avenida</option>
                                    <option value="PLAZA">Plaza</option>
                                    <option value="PASEO">Paseo</option>
                                    <option value="CARRETERA">Carretera</option>
                                    <option value="CAMINO">Camino</option>
                                    <option value="URBANIZACION">Urbanización</option>
                                    <option value="POLIGONO">Polígono</option>
                                </select>
                            ) : (
                                <p>{user.address?.roadType}</p>
                            )}

                        </div>


                        <div className="profile-field">

                            <span>Calle</span>

                            {isEditing ? (
                                <input
                                    type="text"
                                    name="street"
                                    value={formData.address.street}
                                    onChange={handleAddressChange}
                                />
                            ) : (
                                <p>{user.address?.street}</p>
                            )}

                        </div>

                        <div className="profile-field">

                            <span>Número</span>

                            {isEditing ? (
                                <input
                                    type="text"
                                    name="number"
                                    value={formData.address.number}
                                    onChange={handleAddressChange}
                                />
                            ) : (
                                <p>{user.address?.number}</p>
                            )}

                        </div>

                        <div className="profile-field">

                            <span>Ciudad</span>

                            {isEditing ? (
                                <input
                                    type="text"
                                    name="city"
                                    value={formData.address.city}
                                    onChange={handleAddressChange}
                                />
                            ) : (
                                <p>{user.address?.city}</p>
                            )}

                        </div>

                        <div className="profile-field">

                            <span>Código postal</span>

                            {isEditing ? (
                                <input
                                    type="text"
                                    name="postalCode"
                                    value={formData.address.postalCode}
                                    onChange={handleAddressChange}
                                />
                            ) : (
                                <p>{user.address?.postalCode}</p>
                            )}

                        </div>

                    </div>

                </section>

                {(user.rol === 'BOTH' || showOwnerForm) && (

                    <section className="profile-section">

                        <h2>
                            {user.rol === 'BOTH'
                                ? 'Datos de propietario'
                                : 'Ampliar cuenta a propietario'}
                        </h2>

                        {user.rol === 'CUSTOMER' && (
                            <p>
                                Introduce los siguientes datos para convertir
                                tu cuenta en una cuenta de propietario.
                            </p>
                        )}

                        <div className="profile-grid">

                            <div className="profile-field">

                                <span>Tipo de propietario *</span>

                                {isEditing ? (
                                    <select
                                        name="ownerType"
                                        value={formData.owner.ownerType}
                                        onChange={handleOwnerChange}
                                    >
                                        <option value="">Selecciona una opción</option>
                                        <option value="PARTICULAR">Particular</option>
                                        <option value="COMPANY">Empresa</option>
                                    </select>
                                ) : (
                                    <p>{user.owner?.ownerType}</p>
                                )}

                            </div>

                            <div className="profile-field">

                                <span>NIF / CIF *</span>

                                {isEditing ? (
                                    <input
                                        type="text"
                                        name="nifOrCif"
                                        value={formData.owner.nifOrCif}
                                        onChange={handleOwnerChange}
                                    />
                                ) : (
                                    <p>{user.owner?.nifOrCif}</p>
                                )}

                            </div>

                            {user.owner?.ownerType === 'Empresa' && (

                                <div className="profile-field">

                                    <span>Nombre de la empresa</span>

                                    {isEditing ? (

                                        <input
                                            type="text"
                                            name="businessName"
                                            value={formData.owner?.businessName || ''}
                                            onChange={handleOwnerChange}
                                        />

                                    ) : (

                                        <p>{user.owner.businessName}</p>

                                    )}

                                </div>

                            )}

                            <div className="profile-field">

                                <span>Teléfono de propietario *</span>

                                {isEditing ? (
                                    <input
                                        type="tel"
                                        name="phone"
                                        value={formData.owner.phone}
                                        onChange={handleOwnerChange}
                                    />
                                ) : (
                                    <p>{user.owner?.phone}</p>
                                )}

                            </div>

                            <div className="profile-field">

                                <span>Correo electrónico de propietario</span>

                                {isEditing ? (
                                    <input
                                        type="email"
                                        name="email"
                                        value={formData.owner.email}
                                        onChange={handleOwnerChange}
                                    />
                                ) : (
                                    <p>{user.owner?.email || 'No indicado'}</p>
                                )}

                            </div>

                            <div className="profile-field">

                                <span>IBAN *</span>

                                {isEditing ? (
                                    <input
                                        type="text"
                                        name="iban"
                                        value={formData.owner.iban}
                                        onChange={handleOwnerChange}
                                    />
                                ) : (
                                    <p>***********</p>
                                )}

                            </div>

                            <div className="profile-field">

                                <span>Titular de la cuenta bancaria *</span>

                                {isEditing ? (
                                    <input
                                        type="text"
                                        name="nameIban"
                                        value={formData.owner.nameIban}
                                        onChange={handleOwnerChange}
                                    />
                                ) : (
                                    <p>{user.owner?.name || 'No indicado'}</p>
                                )}

                            </div>

                        </div>

                    </section>

                )}

                <section className="profile-section">

                    <h2>Cambiar contraseña</h2>

                    <div className="profile-grid">

                        <div className="profile-field">

                            <span>Contraseña actual</span>

                            <input
                                type="password"
                                name="currentPassword"
                                placeholder="Introduce tu contraseña actual"
                                value={passwordData.currentPassword}
                                onChange={handlePasswordChange}
                            />

                        </div>

                        <div className="profile-field">

                            <span>Nueva contraseña</span>

                            <input
                                type="password"
                                name="password"
                                placeholder="Introduce tu nueva contraseña"
                                value={passwordData.password}
                                onChange={handlePasswordChange}
                            />

                        </div>

                        <div className="profile-field">

                            <span>Repetir nueva contraseña</span>

                            <input
                                type="password"
                                name="validPassword"
                                placeholder="Repite tu nueva contraseña"
                                value={passwordData.validPassword}
                                onChange={handlePasswordChange}
                            />

                        </div>

                    </div>

                    {passwordSuccess && (
                        <p className="profile-success">
                            {passwordSuccess}
                        </p>
                    )}

                    <div className="profile-actions">

                        <button
                            onClick={handleChangePassword}
                            disabled={changingPassword}
                        >
                            {changingPassword ? 'Cambiando contraseña...' : 'Cambiar contraseña'}
                        </button>

                    </div>

                    {error && (
                        <p className="profile-error">{error}</p>
                    )}

                </section>

            </main>

            <Footer nombre="SportSpot" />

        </div>

    )
}

export default Profile
