
import { useEffect, useState } from 'react'
import { Link } from 'react-router-dom'
import Header from '../components/Header'
import Footer from '../components/Footer'
import { useAuth } from '../context/AuthContext'
import {
    getMyBookings,
    cancelBooking,
    getBookingsToAssess,
    assessBooking
} from '../services/bookingService'
import './MyBookings.css'
import Payment from '../components/Payment'

function MyBookings() {

    const { token } = useAuth()

    const [bookings, setBookings] = useState([])
    const [loading, setLoading] = useState(true)
    const [error, setError] = useState(false)
    const [selectedFilter, setSelectedFilter] = useState('ALL')
    const [showPayment, setShowPayment] = useState(false)
    const [selectedBookingId, setSelectedBookingId] = useState(null)
    const [showCancel, setShowCancel] = useState(false)
    const [selectedCancelBooking, setSelectedCancelBooking] = useState(null)
    const [cancelMessage, setCancelMessage] = useState('')
    const [cancelLoading, setCancelLoading] = useState(false)
    const [cancelError, setCancelError] = useState('')
    const [bookingsToAssess, setBookingsToAssess] = useState([])
    const [showAssessment, setShowAssessment] = useState(false)
    const [selectedAssessmentBooking, setSelectedAssessmentBooking] = useState(null)
    const [assessmentPoint, setAssessmentPoint] = useState(5)
    const [assessmentComment, setAssessmentComment] = useState('')
    const [assessmentLoading, setAssessmentLoading] = useState(false)
    const [assessmentError, setAssessmentError] = useState('')

    useEffect(() => {

        async function loadBookings() {
            try {
                setLoading(true)
                setError(false)

                const [myBookings, pendingAssessments] = await Promise.all([
                    getMyBookings(token),
                    getBookingsToAssess(token)
                ])

                setBookings(myBookings)
                setBookingsToAssess(pendingAssessments)

            } catch (error) {
                setError(true)
            } finally {
                setLoading(false)
            }
        }

        if (token) {
            loadBookings()
        } else {
            setLoading(false)
        }

    }, [token])

    function handleCancel(bookingId) {
        setSelectedCancelBooking(bookingId)
        setCancelMessage('')
        setCancelError('')
        setShowCancel(true)
    }

    function handleCloseCancel() {
        setShowCancel(false)
        setSelectedCancelBooking(null)
        setCancelMessage('')
        setCancelError('')
    }

    async function handleConfirmCancel() {

        try {
            setCancelLoading(true)
            setCancelError('')

            await cancelBooking(selectedCancelBooking, cancelMessage, token)

            setBookings(previousBookings =>
                previousBookings.filter(
                    booking => booking.id !== selectedCancelBooking
                )
            )

            handleCloseCancel()

        } catch (error) {
            setCancelError(error.message || 'No se ha podido cancelar la reserva')
        } finally {
            setCancelLoading(false)
        }
    }

    const filteredBookings = selectedFilter === 'TO_ASSESS'
        ? bookingsToAssess
        : bookings.filter(booking => {
            if (selectedFilter === 'ALL') return true
            return booking.state === selectedFilter
        })

    function formatDate(date) {
        return new Date(`${date}T00:00:00`).toLocaleDateString('es-ES', {
            weekday: 'long',
            day: 'numeric',
            month: 'long',
            year: 'numeric'
        })
    }

    function formatPrice(price) {
        return Number(price).toLocaleString('es-ES', {
            style: 'currency',
            currency: 'EUR'
        })
    }

    function getStateLabel(state) {
        const states = {
            PENDING: 'Pendiente',
            CONFIRMED: 'Confirmada',
            COMPLETED: 'Completada'
        }

        return states[state] || state
    }

    function handlePayment(bookingId) {
        setSelectedBookingId(bookingId)
        setShowPayment(true)
    }

    function handleClosePayment() {
        setShowPayment(false)
        setSelectedBookingId(null)
    }

    function handlePaymentSuccess() {
        setBookings(previousBookings =>
            previousBookings.map(booking =>
                booking.id === selectedBookingId
                    ? { ...booking, state: 'CONFIRMED' }
                    : booking
            )
        )

        handleClosePayment()
    }

    function handleOpenAssessment(bookingId) {
        setSelectedAssessmentBooking(bookingId)
        setAssessmentPoint(5)
        setAssessmentComment('')
        setAssessmentError('')
        setShowAssessment(true)
    }

    function handleCloseAssessment() {
        setShowAssessment(false)
        setSelectedAssessmentBooking(null)
        setAssessmentComment('')
        setAssessmentError('')
    }

    async function handleSubmitAssessment() {

        if (!assessmentComment.trim()) {
            setAssessmentError('Debes introducir un comentario')
            return
        }

        try {
            setAssessmentLoading(true)
            setAssessmentError('')

            await assessBooking(
                selectedAssessmentBooking,
                {
                    point: assessmentPoint,
                    comment: assessmentComment.trim()
                },
                token
            )

            setBookingsToAssess(previous =>
                previous.filter(
                    booking => booking.id !== selectedAssessmentBooking
                )
            )

            handleCloseAssessment()

        } catch (error) {
            setAssessmentError(
                error.message || 'No se ha podido enviar la valoración'
            )
        } finally {
            setAssessmentLoading(false)
        }
    }

    return (
        <>
            <Header />

            <main className="my-bookings">

                <section className="my-bookings-header">
                    <h1>Mis reservas</h1>
                    <p>Consulta y gestiona tus reservas deportivas.</p>
                </section>

                {loading && (
                    <p className="bookings-message">Cargando reservas...</p>
                )}

                {error && (
                    <p className="bookings-message error">
                        No se han podido cargar tus reservas.
                    </p>
                )}

                {!loading && !error && (
                    <>

                        {/* Filtros */}
                        <section className="booking-filters">

                            {[
                                { label: 'Todas', value: 'ALL' },
                                { label: 'Pendientes', value: 'PENDING' },
                                { label: 'Confirmadas', value: 'CONFIRMED' },
                                { label: 'Pendientes de valorar', value: 'TO_ASSESS' }
                            ].map(filter => (
                                <button
                                    key={filter.value}
                                    className={selectedFilter === filter.value ? 'active' : ''}
                                    onClick={() => {
                                        setSelectedFilter(filter.value)
                                        handleCloseAssessment()
                                    }}
                                >
                                    {filter.label}
                                </button>
                            ))}

                        </section>

                        {/* Formulario de pago */}
                        {showPayment && (
                            <Payment
                                bookingId={selectedBookingId}
                                token={token}
                                onPaymentSuccess={handlePaymentSuccess}
                                onCancel={handleClosePayment}
                            />
                        )}

                        {/* Formulario de cancelación */}
                        {showCancel && (
                            <section className="cancel-booking-form">

                                <h2>Cancelar reserva</h2>

                                <p>
                                    ¿Estás seguro de que quieres cancelar esta reserva?
                                </p>

                                <label htmlFor="cancelMessage">
                                    Motivo de cancelación (opcional)
                                </label>

                                <textarea
                                    id="cancelMessage"
                                    value={cancelMessage}
                                    onChange={e => setCancelMessage(e.target.value)}
                                    placeholder="Cuéntanos por qué quieres cancelar..."
                                    rows={4}
                                />

                                {cancelError && (
                                    <p className="error">{cancelError}</p>
                                )}

                                <div className="cancel-booking-actions">

                                    <button
                                        type="button"
                                        onClick={handleCloseCancel}
                                        disabled={cancelLoading}
                                    >
                                        Volver
                                    </button>

                                    <button
                                        type="button"
                                        onClick={handleConfirmCancel}
                                        disabled={cancelLoading}
                                    >
                                        {cancelLoading ? 'Cancelando...' : 'Confirmar cancelación'}
                                    </button>

                                </div>

                            </section>
                        )}

                        {/* Contenido de reservas o formulario de valoración */}
                        {showAssessment ? (

                            <section className="assessment-form">

                                <h2>Valorar instalación</h2>

                                <p>¿Qué te ha parecido esta instalación?</p>

                                <div className="assessment-stars">

                                    {[1, 2, 3, 4, 5].map(star => (
                                        <button
                                            key={star}
                                            type="button"
                                            className={star <= assessmentPoint ? 'selected' : ''}
                                            onClick={() => setAssessmentPoint(star)}
                                            aria-label={`${star} estrellas`}
                                        >
                                            ★
                                        </button>
                                    ))}

                                </div>

                                <p className="assessment-score">
                                    {assessmentPoint} de 5 estrellas
                                </p>

                                <label htmlFor="assessmentComment">
                                    Comentario
                                </label>

                                <textarea
                                    id="assessmentComment"
                                    value={assessmentComment}
                                    onChange={e => setAssessmentComment(e.target.value)}
                                    placeholder="Cuéntanos tu experiencia..."
                                    rows={4}
                                />

                                {assessmentError && (
                                    <p className="error">{assessmentError}</p>
                                )}

                                <div className="assessment-actions">

                                    <button
                                        type="button"
                                        onClick={handleCloseAssessment}
                                        disabled={assessmentLoading}
                                    >
                                        Volver
                                    </button>

                                    <button
                                        type="button"
                                        onClick={handleSubmitAssessment}
                                        disabled={assessmentLoading}
                                    >
                                        {assessmentLoading ? 'Enviando...' : 'Enviar valoración'}
                                    </button>

                                </div>

                            </section>

                        ) : filteredBookings.length === 0 ? (

                            <div className="empty-bookings">

                                <h2>
                                    {selectedFilter === 'TO_ASSESS'
                                        ? 'No tienes valoraciones pendientes'
                                        : 'No tienes reservas'}
                                </h2>

                                <p>
                                    {selectedFilter === 'TO_ASSESS'
                                        ? 'Todas tus reservas completadas ya han sido valoradas.'
                                        : bookings.length === 0
                                            ? 'Todavía no has realizado ninguna reserva.'
                                            : 'No tienes reservas en este estado.'}
                                </p>

                                <Link to="/">
                                    Explorar instalaciones
                                </Link>

                            </div>

                        ) : (

                            <section className="booking-list">

                                {filteredBookings.map(booking => (

                                    <div className="booking-card" key={booking.id}>

                                        <div className="booking-card-header">

                                            <img
                                                src={booking.sportfacilitPhoto || '/default-facility.png'}
                                                alt={booking.sportFacilityName}
                                                className="booking-image"
                                            />

                                            <div className="booking-facility-info">

                                                <h2>{booking.sportFacilityName}</h2>

                                                <p>{booking.sportType}</p>

                                                <span className={`booking-state ${booking.state.toLowerCase()}`}>
                                                    {getStateLabel(booking.state)}
                                                </span>

                                            </div>

                                        </div>

                                        <div className="booking-details">

                                            <div>
                                                <span>Fecha</span>
                                                <strong>{formatDate(booking.bookingDate)}</strong>
                                            </div>

                                            <div>
                                                <span>Horario</span>
                                                <strong>
                                                    {booking.startBooking?.slice(0, 5)} - {booking.endBooking?.slice(0, 5)}
                                                </strong>
                                            </div>

                                            <div>
                                                <span>Importe</span>
                                                <strong>{formatPrice(booking.price)}</strong>
                                            </div>

                                            <div className="booking-card-footer">

                                                {booking.state === 'PENDING' && (
                                                    <button
                                                        className="booking-pay-button"
                                                        onClick={() => handlePayment(booking.id)}
                                                    >
                                                        Completar pago
                                                    </button>
                                                )}

                                                {booking.state === 'CONFIRMED' && (
                                                    <button
                                                        className="booking-cancel-button"
                                                        onClick={() => handleCancel(booking.id)}
                                                    >
                                                        Cancelar reserva
                                                    </button>
                                                )}

                                                {selectedFilter === 'TO_ASSESS' && (
                                                    <button
                                                        className="booking-assess-button"
                                                        onClick={() => handleOpenAssessment(booking.id)}
                                                    >
                                                        Valorar instalación
                                                    </button>
                                                )}

                                            </div>

                                        </div>

                                    </div>

                                ))}

                            </section>

                        )}

                    </>
                )}

            </main>

            <Footer />
        </>
    )
}

export default MyBookings
