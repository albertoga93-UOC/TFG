
import './Login.css'
import { useState } from 'react'
import { useSearchParams, useNavigate } from 'react-router-dom'
import { resetPassword } from '../services/authService.js'

function ResetPassword() {

    const [searchParams] = useSearchParams()
    const navigate = useNavigate()

    const token = searchParams.get('token')

    const [password, setPassword] = useState('')
    const [validPassword, setValidPassword] = useState('')
    const [error, setError] = useState('')
    const [success, setSuccess] = useState('')

    const handleSubmit = async (event) => {
        event.preventDefault()

        try {
            setError('')
            setSuccess('')

            if (!token) {
                setError('El enlace de recuperación no es válido')
                return
            }

            if (password !== validPassword) {
                setError('Las contraseñas no coinciden')
                return
            }

            await resetPassword({
                token,
                password,
                validPassword
            })

            setSuccess('Tu contraseña se ha actualizado correctamente')

        } catch (error) {
            setError(error.message)
        }
    }

    return (
        <main className="login">

            <form className="data-login" onSubmit={handleSubmit}>

                <div className="login-brand">
                    <span>ReservaMe</span>
                </div>

                <div className="login-heading">
                    <h1>Recuperar contraseña</h1>
                    <p>Introduce tu nueva contraseña para recuperar el acceso a tu cuenta.</p>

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

                {!success && (
                    <>
                        <div className="login-fields">

                            <div className="login-field">
                                <label htmlFor="password">Nueva contraseña</label>
                                <input
                                    id="password"
                                    type="password"
                                    placeholder="Introduce tu nueva contraseña"
                                    value={password}
                                    onChange={(e) => setPassword(e.target.value)}
                                    required
                                />
                            </div>

                            <div className="login-field">
                                <label htmlFor="validPassword">Repetir contraseña</label>
                                <input
                                    id="validPassword"
                                    type="password"
                                    placeholder="Repite tu nueva contraseña"
                                    value={validPassword}
                                    onChange={(e) => setValidPassword(e.target.value)}
                                    required
                                />
                            </div>

                        </div>

                        <button className="login-button" type="submit">
                            Cambiar contraseña
                        </button>
                    </>
                )}

                {success && (
                    <button
                        className="login-button"
                        type="button"
                        onClick={() => navigate('/login')}
                    >
                        Volver al inicio de sesión
                    </button>
                )}

            </form>

        </main>
    )
}

export default ResetPassword
