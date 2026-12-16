
import './Header.css'
import { Link, useNavigate } from 'react-router-dom'
import { useAuth } from '../context/AuthContext'

function Header() {

    const { user, isAuthenticated, loading, logout } = useAuth()
    const navigate = useNavigate()

    const handleLogout = () => {
        logout()
        navigate('/')
    }

    return (
        <header className="header">
            <div className="header-container">

                <Link to="/" className="header-logo">
                    SportSpot
                </Link>

                <nav className="header-nav">
                    <Link to="/">Inicio</Link>
                    <Link to="/#featured-facilities">Instalaciones</Link>
                </nav>

                <div className="header-actions">

                    {!loading && (
                        <>
                            {isAuthenticated ? (
                                <>
                                    <Link to="/profile">
                                        Mi perfil
                                    </Link>

                                    <Link to="/my-bookings">
                                        Mis reservas
                                    </Link>

                                    <Link to="/notifications">
                                        Notificaciones
                                    </Link>

                                    {user?.rol === 'BOTH' && (
                                        <Link to="/my-facilities">
                                            Mis instalaciones
                                        </Link>
                                    )}

                                    <button
                                        className="logout-button"
                                        onClick={handleLogout}
                                    >
                                        Cerrar sesión
                                    </button>
                                </>
                            ) : (
                                <>
                                    <Link to="/login" className="login-link">
                                        Iniciar sesión
                                    </Link>

                                    <Link to="/register" className="register-button">
                                        Registrarse
                                    </Link>
                                </>
                            )}
                        </>
                    )}

                </div>

            </div>
        </header>
    )
}

export default Header
