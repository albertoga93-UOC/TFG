import BookingConfirmation from '../components/BookingConfirmation'
import { useParams } from 'react-router-dom'
import { useState, useEffect } from 'react'
import Header from '../components/Header'
import Footer from '../components/Footer'
import './FacilityDetails.css'
import { MapPin, CalendarDays } from 'lucide-react'
import 'leaflet/dist/leaflet.css'
import { MapContainer, TileLayer, Marker, Popup } from 'react-leaflet'
import Availability from '../components/Availability.jsx'
import { createBooking } from '../services/bookingService'
import { useAuth } from '../context/AuthContext'
import Payment from '../components/Payment'
import API_URL from "../services/api.js";


function FacilityDetails() {

    const { id } = useParams()
    const { user, token } = useAuth()

    const [facility, setFacility] = useState(null)
    const [loading, setLoading] = useState(true)
    const [error, setError] = useState(false)
    const [selectedPhoto, setSelectedPhoto] = useState(null)
    const [showAllAssessments, setShowAllAssessments] = useState(false)
    const [showdates, setShowDates] = useState(false)
    const [allAssessments, setAllAssessments] = useState([])
    const [assessmentPage, setAssessmentPage] = useState(0)
    const [hasMoreAssessments, setHasMoreAssessments] = useState(true)
    const [loadingAssessments, setLoadingAssessments] = useState(false)
    const [assessmentError, setAssessmentError] = useState(false)
    const [bookingId, setBookingId] = useState(null)
    const [showPayment, setShowPayment] = useState(false)
    const [paymentError, setPaymentError] = useState(null)
    const [confirmedBooking, setConfirmedBooking] = useState(null)

    const photos = [...(facility?.sportFacilityPhotos ?? [])].sort(
        (a, b) => a.sortOrder - b.sortOrder
    )

    const assessments = [...(facility?.assessments ?? [])]

    const days = {
        MONDAY: 'Lunes',
        TUESDAY: 'Martes',
        WEDNESDAY: 'Miércoles',
        THURSDAY: 'Jueves',
        FRIDAY: 'Viernes',
        SATURDAY: 'Sábado',
        SUNDAY: 'Domingo'
    }

    const groupedTimeSlots = (facility?.timeSlots ?? []).reduce((groups, slot) => {

        if (!groups[slot.dayOfWeek]) {
            groups[slot.dayOfWeek] = []
        }

        groups[slot.dayOfWeek].push(slot)

        return groups

    }, {})



    useEffect(() => {

        async function loadFacility() {

            setLoading(true)
            setError(false)
            setFacility(null)

            setAllAssessments([])
            setAssessmentPage(0)
            setHasMoreAssessments(true)
            setShowAllAssessments(false)
            setAssessmentError(false)

            try {

                const response = await fetch(`${API_URL}/search/${id}`)

                if (!response.ok) {
                    throw new Error('Error al cargar la instalación')
                }

                const data = await response.json()

                setFacility(data)

            } catch (error) {
                setError(true)
            } finally {
                setLoading(false)
            }
        }

        loadFacility()

    }, [id])

    async function loadAllAssessments() {

        setLoadingAssessments(true)
        setAssessmentError(false)

        try {

            const response = await fetch(
                `${API_URL}/search/${id}/assessments?page=0&size=10`
            )

            if (!response.ok) {
                throw new Error('Error al cargar las valoraciones')
            }

            const data = await response.json()

            setAllAssessments(data.content)
            setAssessmentPage(data.number + 1)
            setHasMoreAssessments(!data.last)
            setShowAllAssessments(true)

        } catch (error) {
            setAssessmentError(true)
        } finally {
            setLoadingAssessments(false)
        }
    }

    async function loadMoreAssessments() {

        setLoadingAssessments(true)
        setAssessmentError(false)

        try {

            const response = await fetch(
                `${API_URL}/search/${id}/assessments?page=${assessmentPage}&size=10`
            )

            if (!response.ok) {
                throw new Error('Error al cargar más valoraciones')
            }

            const data = await response.json()

            setAllAssessments(previous => [
                ...previous,
                ...data.content
            ])

            setAssessmentPage(data.number + 1)
            setHasMoreAssessments(!data.last)

        } catch (error) {
            setAssessmentError(true)
        } finally {
            setLoadingAssessments(false)
        }
    }

    async function toggleAllAssessments() {

        if (showAllAssessments) {
            setShowAllAssessments(false)
            return
        }

        if (allAssessments.length > 0) {
            setShowAllAssessments(true)
            return
        }

        await loadAllAssessments()
    }


    function assessmentRender(point) {

        if (point === 1) return <p>★</p>
        if (point === 2) return <p>★★</p>
        if (point === 3) return <p>★★★</p>
        if (point === 4) return <p>★★★★</p>
        if (point === 5) return <p>★★★★★</p>

    }

    async function handleBooking(bookingData) {

        if (!user) {
            alert('Debes iniciar sesión para reservar')
            return
        }

        try {
            setPaymentError(null)

            const bookingRequest = {
                startBooking: `${bookingData.date}T${bookingData.startHour}`,
                endBooking: `${bookingData.date}T${bookingData.endHour}`
            }

            const id = await createBooking(facility.id, bookingRequest, token)

            setBookingId(id)
            setShowPayment(true)
            setShowDates(false)

        } catch (error) {
            setPaymentError(error.message || 'No se ha podido crear la reserva')
        }
    }


    function handlePaymentSuccess(paymentData) {
        setShowPayment(false)
        setConfirmedBooking(paymentData)

    }


    return (

        <div className="facility-detail">

            <Header />

            <main>

                {loading && <p>Cargando instalación...</p>}

                {error && <p>No se ha podido cargar la instalación</p>}

                {!loading && !error && !facility && (
                    <p>Instalación no encontrada</p>
                )}

                {!loading && !error && facility && (

                    <div className="facility-detail-content">

                        <h1>{facility.name}</h1>

                        <div className={`facility-photos ${photos.length === 1 ? 'single-photo' : ''}`}>

                            {photos.length > 0 ? (

                                <img
                                    className="principal-photo"
                                    src={photos[0].url}
                                    alt={facility.name}
                                    onClick={() => setSelectedPhoto(0)}
                                />

                            ) : (

                                <img
                                    className="principal-photo"
                                    src="/default-facility.jpg"
                                    alt="Imagen predeterminada de instalación deportiva"
                                />

                            )}

                            {photos.length > 1 && (

                                <div className="secondary-photo">

                                    {photos.slice(1, 5).map(photo => (

                                        <img
                                            key={photo.sortOrder}
                                            src={photo.url}
                                            alt={facility.name}
                                            onClick={() => setSelectedPhoto(photos.indexOf(photo))}
                                        />

                                    ))}

                                </div>

                            )}

                        </div>


                        {selectedPhoto !== null && (

                            <div className="photo-viewer">

                                <button onClick={() => setSelectedPhoto(null)}>
                                    ×
                                </button>

                                <img
                                    src={photos[selectedPhoto]?.url}
                                    alt={facility.name}
                                />

                            </div>

                        )}


                        <div>

                            <div className="description">

                                <h2>Sobre {facility.name}</h2>

                                <p>{facility.description}</p>

                            </div>


                            <div className="facility-info-map">

                                <div className="facility-info-hour">

                                    <div className="facility-info">

                                        <div className="facility-location">

                                            <MapPin />
                                            <span>{facility.city}</span>

                                        </div>


                                        <div className="facility-rating">

                                            <span className="rating-star">★</span>

                                            <span className="rating-value">
                                                 {facility.averageAssessment != null
                                                     ? facility.averageAssessment.toFixed(1)
                                                     : '—'}
                                            </span>

                                            <span>
                                                ({facility.numAssesment} Valoraciones)
                                            </span>

                                        </div>


                                        <div className="facility-price">

                                            <p>
                                                {facility.pricePerHour} €
                                                <span>/ hora</span>
                                            </p>

                                        </div>


                                        <button
                                            className="booking-button"
                                            onClick={() => setShowDates(!showdates)}
                                        >
                                            <CalendarDays />
                                            Reserva ahora
                                        </button>

                                    </div>


                                    <div className="facility-hour">

                                        <h2>Horario de apertura</h2>

                                        {Object.entries(groupedTimeSlots).map(([day, slots]) => (

                                            <div className="time-slot" key={day}>

                                                <span>{days[day]}</span>

                                                <div className="time-slot-hours">

                                                    {slots.map((slot, index) => (

                                                        <span key={index}>
                                                            {slot.startHour.slice(0, 5)} - {slot.closeHour.slice(0, 5)}
                                                        </span>

                                                    ))}

                                                </div>

                                            </div>

                                        ))}

                                    </div>

                                </div>


                                <div className="facility-map">

                                    <div className="facility-leaflet">

                                        <MapContainer
                                            center={[facility.latitude, facility.longitude]}
                                            zoom={15}
                                            scrollWheelZoom={false}
                                            style={{ height: '100%', width: '100%' }}
                                        >

                                            <TileLayer
                                                attribution='&copy; OpenStreetMap contributors'
                                                url="https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png"
                                            />

                                            <Marker position={[facility.latitude, facility.longitude]}>

                                                <Popup>
                                                    {facility.name}
                                                </Popup>

                                            </Marker>

                                        </MapContainer>

                                    </div>


                                    <a
                                        href={`https://www.google.com/maps/dir/?api=1&destination=${facility.latitude},${facility.longitude}`}
                                        target="_blank"
                                        rel="noopener noreferrer"
                                        className="map-directions"
                                    >
                                        Cómo llegar con Google Maps
                                    </a>

                                </div>

                            </div>

                        </div>


                        <div className="availability">

                            {showdates && <Availability facilityId={facility.id} onContinue={handleBooking} />}

                            {showPayment && (
                                <Payment
                                    bookingId={bookingId}
                                    token={token}
                                    onPaymentSuccess={handlePaymentSuccess}
                                    onCancel={() => {
                                        setShowPayment(false)
                                        setBookingId(null)
                                        setShowDates(true)
                                    }}
                                />
                            )}

                            {confirmedBooking && (
                                <BookingConfirmation
                                    booking={confirmedBooking}
                                    onClose={() => {
                                        setConfirmedBooking(null)
                                        setBookingId(null)
                                    }}
                                />
                            )}

                        </div>

                        <div className="assessment">

                            <h2>Valoraciones</h2>

                            {(showAllAssessments ? allAssessments : assessments).map((assessment, index) => (

                                <div key={assessment.id ?? index}>

                                    <div className="star-name">

                                        <p className="user-avatar">
                                            {(assessment.userName ?? '?').slice(0, 2).toUpperCase()}
                                        </p>

                                        {assessmentRender(assessment.point)}

                                    </div>

                                    <div>
                                        <p>{assessment.comment}</p>
                                    </div>

                                </div>

                            ))}


                            {assessmentError && (

                                <p>
                                    No se han podido cargar las valoraciones. Inténtalo de nuevo.
                                </p>

                            )}

                            <div className="button">
                                {facility.numAssesment > 5 && (

                                    <button className="go-booking-button"
                                        onClick={toggleAllAssessments}
                                        disabled={loadingAssessments}
                                    >
                                        {loadingAssessments
                                            ? 'Cargando...'
                                            : showAllAssessments
                                                ? 'Mostrar menos'
                                                : 'Ver todas las valoraciones'
                                        }
                                    </button>

                                )}


                                {showAllAssessments && hasMoreAssessments && (

                                    <button
                                        className="go-booking-button"
                                        onClick={loadMoreAssessments}
                                        disabled={loadingAssessments}
                                    >
                                        {loadingAssessments
                                            ? 'Cargando...'
                                            : 'Cargar más valoraciones'
                                        }
                                    </button>

                                )}
                            </div>

                        </div>

                    </div>

                )}

            </main>
            <Footer nombre="SportSpot" />

        </div>

    )

}

export default FacilityDetails
