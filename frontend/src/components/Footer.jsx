
import './Footer.css'
import { Link } from 'react-router-dom'
import { useAuth } from '../context/AuthContext'

function Footer({ nombre }) {

    const { user, isAuthenticated, loading } = useAuth()

    return (
        <footer className="footer">

            <div className="footer-container">

                <div className="footer-brand">
                    <h2>{nombre}</h2>

                    <p>
                        Encuentra instalaciones deportivas
                        y reserva tu espacio para disfrutar del deporte.
                    </p>
                </div>

                <div className="footer-links">
                    <h3>Explora</h3>

                    <Link to="/">Inicio</Link>
                    <Link to="/#featured-facilities">Instalaciones</Link>
                    <Link to="/#search-facilities">Buscar instalación</Link>
                </div>

                {!loading && (
                    <div className="footer-links">
                        <h3>Tu cuenta</h3>

                        {isAuthenticated ? (
                            <>
                                <Link to="/profile">Mi perfil</Link>
                                <Link to="/my-bookings">Mis reservas</Link>
                                <Link to="/notifications">Notificaciones</Link>

                                {user?.rol === 'BOTH' && (
                                    <Link to="/my-facilities">
                                        Mis instalaciones
                                    </Link>
                                )}
                            </>
                        ) : (
                            <>
                                <Link to="/login">Iniciar sesión</Link>
                                <Link to="/register">Registrarse</Link>
                            </>
                        )}
                    </div>
                )}

            </div>

            <div className="footer-bottom">
                <p>
                    © {new Date().getFullYear()} {nombre}.
                    Todos los derechos reservados.
                </p>
            </div>

        </footer>
    )
}

export default Footer
