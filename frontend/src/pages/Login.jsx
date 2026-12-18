import { useLocation, useNavigate } from 'react-router-dom'
import './Login.css'
import { useState } from 'react'
import { Link } from 'react-router-dom'
import { useAuth } from '../context/AuthContext'
import { forgotPassword } from '../services/authService.js'

function Login() {

    const [email, setEmail] = useState('')
    const [password, setPassword] = useState('')
    const { login } = useAuth()
    const [error, setError] = useState('')
    const navigate = useNavigate()
    const location = useLocation()
    const [resetPassword, setResetPassword] = useState(false)
    const [success, setSuccess] = useState('')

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

    const handleResetPassword = async (event) => {
        event.preventDefault()

        try {
            setSuccess('')
            setError('')
            await forgotPassword(email)

            setSuccess('Si el correo electrónico está registrado, recibirás un enlace para recuperar tu contraseña')


        } catch (error) {
            setError(error.message)
        }
    }

    return (
        <main className="login">

            {!resetPassword &&(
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
                       <button
                           type="button"
                           className="forgot-password-button"
                           onClick={() => setResetPassword(true)}
                       >
                           ¿Has olvidado tu contraseña?
                       </button>
                    </div>

                    <button className="login-button" type="submit">
                        Iniciar sesión
                    </button>

                    <div className="login-register">
                        ¿Todavía no tienes cuenta?
                        <Link to="/register"> Regístrate</Link>
                    </div>

                </form>
                )}

            {resetPassword &&(
                <form className="data-login" onSubmit={handleResetPassword}>

                    <div className="login-brand">
                        <span>ReservaMe</span>
                    </div>

                    <div className="login-heading">
                        <p>Introduce el correo electronico con el que te registraste, te enviaremos un enlace de recuperación.</p>
                        {error && (
                            <div className="login-error">
                                {error}
                            </div>
                        )}

                        {success && (
                            <div className="login-success">
                                {success}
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

                    </div>

                    <div className="login-forgot">
                        <button
                            type="button"
                            className="forgot-password-button"
                            onClick={() => setResetPassword(false)}
                        >
                            Volver al inicio de sesión
                        </button>
                    </div>

                    <button className="login-button" type="submit">
                        Recuperar contraseña
                    </button>

                    <div className="login-register">
                        ¿Todavía no tienes cuenta?
                        <Link to="/register"> Regístrate</Link>
                    </div>

                </form>

            )}
        </main>
    )
}

export default Login
