
import { useEffect, useState } from 'react'
import Header from '../components/Header'
import Footer from '../components/Footer'
import { getNotification, readNotification } from '../services/notificationsService'
import { useAuth } from '../context/AuthContext'
import './MyNotification.css'

function MyNotification() {

    const { token, user } = useAuth()

    const [notifications, setNotifications] = useState([])
    const [loading, setLoading] = useState(true)
    const [error, setError] = useState(null)
    const [processing, setProcessing] = useState([])
    const [actionError, setActionError] = useState("")

    useEffect(() => {

        async function loadNotifications() {
            try {
                setLoading(true)
                setError(null)

                const data = await getNotification(token)
                setNotifications(data)

            } catch (error) {
                setError(error.message || "No se han podido cargar las notificaciones")
            } finally {
                setLoading(false)
            }
        }

        if (token) {
            loadNotifications()
        }

    }, [token])


    function formatDate(date) {
        return new Date(date).toLocaleString("es-ES", {
            day: "2-digit",
            month: "long",
            year: "numeric",
            hour: "2-digit",
            minute: "2-digit"
        })
    }


    async function handleReadNotification(id) {
        try {
            setActionError("")
            setProcessing(previous => [...previous, id])

            await readNotification(id, token)

            setNotifications(previous =>
                previous.filter(notification => notification.id !== id)
            )

        } catch (error) {
            setActionError(error.message || "No se ha podido eliminar la notificación")
        } finally {
            setProcessing(previous =>
                previous.filter(notificationId => notificationId !== id)
            )
        }
    }



    function renderNotificationList(list) {

        if (list.length === 0) {
            return (
                <p className="notification-empty">
                    No tienes notificaciones en esta categoría.
                </p>
            )
        }

        return (
            <div className="notification-list">

                {list.map(notification => (

                    <div
                        key={notification.id}
                        className="notification-card"
                    >

                        <div className="notification-card-header">
                            <h3>
                                {notification.type.replaceAll("_", " ")}
                            </h3>
                        </div>

                        <p className="notification-message">
                            {notification.message}
                        </p>

                        <div className="notification-card-footer">

                            <div className="notification-info">
                                <span>
                                    Contexto: {notification.context === "CUSTOMER"
                                    ? "Cliente"
                                    : "Propietario"}
                                </span>

                                <span>
                                    {formatDate(notification.creationDate)}
                                </span>
                            </div>

                            <button
                                className="notification-delete-button"
                                onClick={() => handleReadNotification(notification.id)}
                                disabled={processing.includes(notification.id)}
                            >
                                {processing.includes(notification.id)
                                    ? "Procesando..."
                                    : "Eliminar notificación"}
                            </button>

                        </div>

                    </div>

                ))}

            </div>
        )
    }


    const customerNotifications = notifications.filter(
        notification => notification.context === "CUSTOMER"
    )

    const ownerNotifications = notifications.filter(
        notification => notification.context === "OWNER"
    )


    return (
        <>
            <Header />

            <main className="notification-page">

                <div className="notification-header">
                    <h1>Mis notificaciones</h1>
                    <p>Consulta las novedades de tu actividad en SportSpot.</p>
                </div>

                {actionError && (
                    <p className="notification-error">
                        {actionError}
                    </p>
                )}

                {loading ? (

                    <p className="notification-message">
                        Cargando notificaciones...
                    </p>

                ) : error ? (

                    <p className="notification-error">
                        {error}
                    </p>

                ) : notifications.length === 0 ? (

                    <div className="notification-empty">
                        <h3>No tienes notificaciones</h3>
                        <p>Cuando haya novedades, aparecerán aquí.</p>
                    </div>

                ) : (

                    <>
                        {user?.rol === "CUSTOMER" && (
                            <section className="notification-section">
                                <h2>Mis notificaciones como cliente</h2>
                                {renderNotificationList(customerNotifications)}
                            </section>
                        )}

                        {user?.rol === "BOTH" && (
                            <>
                                <section className="notification-section">
                                    <h2>Actividad como cliente</h2>
                                    {renderNotificationList(customerNotifications)}
                                </section>

                                <section className="notification-section">
                                    <h2>Actividad como propietario</h2>
                                    {renderNotificationList(ownerNotifications)}
                                </section>
                            </>
                        )}
                    </>

                )}

            </main>

            <Footer />
        </>
    )
}

export default MyNotification
