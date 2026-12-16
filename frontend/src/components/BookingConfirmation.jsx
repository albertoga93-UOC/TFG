
import './BookingConfirmation.css'

function BookingConfirmation({ booking, onClose }) {

    const bookingDate = new Date(`${booking.bookingDate}T00:00:00`)

    const formattedDate = bookingDate.toLocaleDateString('es-ES', {
        weekday: 'long',
        day: 'numeric',
        month: 'long',
        year: 'numeric'
    })

    const formattedAmount = Number(booking.amount).toLocaleString('es-ES', {
        style: 'currency',
        currency: 'EUR'
    })

    return (
        <section className="confirmation-container">

            <div className="confirmation-icon">
                ✓
            </div>

            <h2>¡Reserva confirmada!</h2>

            <p className="confirmation-message">
                Tu pago se ha realizado correctamente.
            </p>

            <div className="confirmation-details">

                <h3>Detalles de tu reserva</h3>

                <div className="confirmation-detail">
                    <span>Instalación</span>
                    <strong>{booking.facilityName}</strong>
                </div>

                <div className="confirmation-detail">
                    <span>Fecha</span>
                    <strong>{formattedDate}</strong>
                </div>

                <div className="confirmation-detail">
                    <span>Horario</span>
                    <strong>
                        {booking.startHour.slice(0, 5)} - {booking.endHour.slice(0, 5)}
                    </strong>
                </div>

                <div className="confirmation-detail">
                    <span>Estado de la reserva</span>
                    <strong>Confirmada</strong>
                </div>

                <div className="confirmation-detail">
                    <span>Importe pagado</span>
                    <strong>{formattedAmount}</strong>
                </div>

            </div>

            <button onClick={onClose}>
                Volver a la instalación
            </button>

        </section>
    )
}

export default BookingConfirmation
