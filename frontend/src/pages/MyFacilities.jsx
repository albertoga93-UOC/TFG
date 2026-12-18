import './MyFacilities.css'
import Footer from "../components/Footer.jsx";
import Header from "../components/Header.jsx";
import { useEffect, useState } from "react";
import { useAuth } from "../context/AuthContext.jsx";
import { getOwnerFacilities, getMyOwnerBooking, cancelOwnerBooking, deleteSportFacility } from "../services/bookingService.js";
import { Link } from "react-router-dom";

function MyFacilities() {
    const { token } = useAuth();
    const [facilities, setFacilities] = useState([]);
    const [bookings, setBookings] = useState([]);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState("");
    const [showBookings, setShowBookings] = useState(false);
    const [selectedBooking, setSelectedBooking] = useState(null);
    const [cancelMessage, setCancelMessage] = useState("");
    const [deletingFacility, setDeletingFacility] = useState(null);

    useEffect(() => {
        async function loadFacilities() {
            try {
                setLoading(true);
                setError("");

                const data = await getOwnerFacilities(token);
                setFacilities(data);
            } catch (error) {
                setError(error.message);
            } finally {
                setLoading(false);
            }
        }

        if (token) {
            loadFacilities();
        }
    }, [token]);

    async function handleShowBookings() {
        try {
            setLoading(true);
            setError("");

            const data = await getMyOwnerBooking(token);
            setBookings(data);
            setShowBookings(true);

        } catch (error) {
            setError(error.message);
        } finally {
            setLoading(false);
        }
    }

    async function handleCancelBooking(bookingId) {
        try {
            setError("");

            await cancelOwnerBooking(bookingId, cancelMessage, token);

            setBookings(previous =>
                previous.map(booking =>
                    booking.id === bookingId
                        ? { ...booking, state: "CANCELED" }
                        : booking
                )
            );

            setSelectedBooking(null);
            setCancelMessage("");

        } catch (error) {
            setError(error.message);
        }
    }

    async function handleDeleteFacility(facilityId) {
        const confirmDelete = window.confirm(
            "¿Estás seguro de que quieres eliminar esta instalación? Esta acción dará de baja la instalación."
        );

        if (!confirmDelete) {
            return;
        }

        try {
            setError("");
            setDeletingFacility(facilityId);

            await deleteSportFacility(facilityId, token);

            setFacilities(previous =>
                previous.filter(facility => facility.id !== facilityId)
            );

        } catch (error) {
            setError(error.message);
        } finally {
            setDeletingFacility(null);
        }
    }

    return (
        <>
            <Header />

            <main>
                <div className="my-facilities-header">
                    <div>
                        <h1>Mis instalaciones</h1>
                        <p>Gestiona tus instalaciones deportivas.</p>
                    </div>

                    <div className="headers-button">
                        {!showBookings &&
                            <Link to="/create-facility" className="header-button">
                                Nueva instalación
                            </Link>
                        }

                        <button
                            className="header-button"
                            onClick={showBookings
                                ? () => setShowBookings(false)
                                : handleShowBookings
                            }
                            disabled={loading}
                        >
                            {showBookings
                                ? "Volver a mis instalaciones"
                                : "Ver reservas"
                            }
                        </button>
                    </div>
                </div>

                {loading && <p>Cargando...</p>}

                {error && <p>{error}</p>}

                {!loading && !error && !showBookings && facilities.length === 0 && (
                    <p>Aún no tienes instalaciones deportivas.</p>
                )}

                {!loading && !error && !showBookings && facilities.length > 0 && (
                    <div className="my-facilities-list">
                        {facilities.map(facility => (
                            <div key={facility.id} className="my-facility-card">
                                <img
                                    src={facility.sportFacilityPhotos || "/default-facility.jpg"}
                                    alt={facility.name}
                                />

                                <div className="my-facility-info">
                                    <h2>{facility.name}</h2>
                                    <p>{facility.sportType}</p>
                                    <p>{facility.city}</p>
                                </div>

                                <div className="target-buttons">
                                    <Link
                                        to={`/facilities/${facility.id}/edit`}
                                        className="target-button"
                                    >
                                        Editar instalación
                                    </Link>

                                    <button
                                        className="target-button"
                                        onClick={() => handleDeleteFacility(facility.id)}
                                        disabled={deletingFacility === facility.id}
                                    >
                                        {deletingFacility === facility.id
                                            ? "Eliminando..."
                                            : "Eliminar instalación"
                                        }
                                    </button>
                                </div>
                            </div>
                        ))}
                    </div>
                )}

                {!loading && !error && showBookings && (
                    <div className="owner-bookings-list">
                        <h2>Reservas de mis instalaciones</h2>

                        {bookings.length === 0 ? (
                            <p>Aún no tienes reservas en tus instalaciones.</p>
                        ) : (
                            bookings.map(booking => (
                                <div key={booking.id} className="owner-booking-card">

                                    <div className="owner-booking-header">
                                        <h3>{booking.sportFacilityname}</h3>

                                        <span className={`booking-state ${booking.state.toLowerCase()}`}>
                                            {booking.state}
                                        </span>
                                    </div>

                                    <div className="owner-booking-info">
                                        <p>
                                            <strong>Cliente:</strong> {booking.userName}
                                        </p>

                                        <p>
                                            <strong>Email:</strong> {booking.email}
                                        </p>

                                        <p>
                                            <strong>Fecha:</strong> {booking.date}
                                        </p>

                                        <p>
                                            <strong>Horario:</strong> {booking.startBooking} - {booking.endBooking}
                                        </p>
                                    </div>

                                    {booking.state === "CONFIRMED" && (
                                        <div className="owner-booking-actions">
                                            <button
                                                className="cancel-owner-booking-button"
                                                onClick={() => {
                                                    setSelectedBooking(booking.id);
                                                    setCancelMessage("");
                                                }}
                                            >
                                                Cancelar reserva
                                            </button>
                                        </div>
                                    )}

                                </div>
                            ))
                        )}
                    </div>
                )}

                {selectedBooking !== null && (
                    <div className="cancel-booking-modal">
                        <div className="cancel-booking-content">
                            <h2>Cancelar reserva</h2>

                            <p>
                                Indica al cliente el motivo de la cancelación.
                            </p>

                            <textarea
                                value={cancelMessage}
                                onChange={(e) => setCancelMessage(e.target.value)}
                                placeholder="Escribe el motivo de la cancelación..."
                                rows="4"
                            />

                            <div className="cancel-booking-buttons">
                                <button
                                    onClick={() => {
                                        setSelectedBooking(null);
                                        setCancelMessage("");
                                    }}
                                >
                                    Volver
                                </button>

                                <button
                                    onClick={() => handleCancelBooking(selectedBooking)}
                                >
                                    Confirmar cancelación
                                </button>
                            </div>
                        </div>
                    </div>
                )}
            </main>

            <Footer />
        </>
    );
}

export default MyFacilities;
