import { useLocation, useNavigate } from 'react-router-dom'
import './Login.css'
import { useState } from 'react'
import { Link } from 'react-router-dom'
import { useAuth } from '../context/AuthContext'

function Login() {

    const [email, setEmail] = useState('')
    const [password, setPassword] = useState('')
    const { login } = useAuth()
    const [error, setError] = useState('')
    const navigate = useNavigate()
    const location = useLocation()

    const handleSubmit = async (event) => {
        event.preventDefault()

        try{
            await login(email, password)
            const destination = location.state?.from || '/'

            navigate(destination, { replace: true })

        }catch (error) {
            setError('El usuario o la contraseña son incorrecta.')
        }
    }

    return (
        <main className="login">
            <form className="data-login" onSubmit={handleSubmit}>

                <div className="login-brand">
                    <span>ReservaMe</span>
                </div>

                <div className="login-heading">
                    <h1>¡Bienvenido de nuevo!</h1>
                    <p>Accede a tu cuenta para reservar instalaciones deportivas.</p>
                    {error && (
                        <div className="login-error">
                            {error}
                        </div>
                    )}
                </div>

                <div className="login-fields">

                    <div className="login-field">
                        <label htmlFor="email">Correo electrónico</label>
                        <input
                            id="email"
                            type="email"
                            placeholder="ejemplo@correo.com"
                            value={email}
                            onChange={(e) => {
                                setEmail(e.target.value);
                                setError('');

                            }}
                            required
                        />
                    </div>

                    <div className="login-field">
                        <label htmlFor="password">Contraseña</label>
                        <input
                            id="password"
                            type="password"
                            placeholder="Introduce tu contraseña"
                            value={password}
                            onChange={(e) => {
                                setPassword(e.target.value);
                                setError('');
                            }}
                            required
                        />
                    </div>

                </div>

                <div className="login-forgot">
                    <Link to="/forgot-password">¿Has olvidado tu contraseña?</Link>
                </div>

                <button className="login-button" type="submit">
                    Iniciar sesión
                </button>

                <div className="login-register">
                    ¿Todavía no tienes cuenta?
                    <Link to="/register"> Regístrate</Link>
                </div>

            </form>
        </main>
    )
}

export default Login
