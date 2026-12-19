
import { useState, useEffect } from 'react'
import { DayPicker } from '@daypicker/react'
import '@daypicker/react/style.css'
import './Availability.css'
import API_URL from "../services/api.js";

function Availability({ facilityId, onContinue }) {

    const [selected, setSelected] = useState(new Date())
    const [selectedSlot, setSelectedSlot] = useState(null)

    const [error, setError] = useState(false)
    const [availability, setAvailability] = useState(null)
    const [loading, setLoading] = useState(true)

    const year = selected.getFullYear()
    const month = String(selected.getMonth() + 1).padStart(2, '0')
    const day = String(selected.getDate()).padStart(2, '0')

    const formattedDate = `${year}-${month}-${day}`

    useEffect(() => {

        setSelectedSlot(null)

        async function getAvailability() {

            try {
                setError(false)
                setLoading(true)

                const response = await fetch(
                    `${API_URL}/search/${facilityId}/availability?date=${formattedDate}`
                )

                if (!response.ok) {
                    throw new Error('Error al consultar disponibilidad')
                }

                const data = await response.json()

                setAvailability(data.availableSlot)

            } catch (error) {
                setError(true)
            } finally {
                setLoading(false)
            }
        }

        getAvailability()

    }, [formattedDate, facilityId])

    function handleContinue() {

        if (!selectedSlot) return

        onContinue({
            date: formattedDate,
            startHour: selectedSlot.starHour,
            endHour: selectedSlot.endHour
        })
    }

    return (

        <section className="availability-container">

            <div className="availability-info-container">

                <div className="availability-calendar-container">

                    <DayPicker
                        mode="single"
                        selected={selected}
                        onSelect={date => {
                            if (date) setSelected(date)
                        }}
                        showOutsideDays
                        disabled={{ before: new Date() }}
                        className="availability-calendar"
                    />

                </div>

                <div className="availability-hours">

                    {loading && <p>Consultando horarios...</p>}

                    {error && <p>No se han podido consultar los horarios.</p>}

                    {!loading && !error && availability?.map((slot, index) => (

                        <button
                            key={index}
                            type="button"
                            onClick={() => setSelectedSlot(
                                selectedSlot === slot ? null : slot
                            )}
                            className={`availability-hour-button ${
                                selectedSlot === slot ? 'selected' : ''
                            }`}
                        >
                            {slot.starHour.slice(0, 5)} - {slot.endHour.slice(0, 5)}
                        </button>

                    ))}

                    {!loading && !error && availability?.length === 0 && (
                        <p>No hay horarios disponibles para este día.</p>
                    )}

                </div>

            </div>

            <button
                className="go-booking-button"
                type="button"
                onClick={handleContinue}
                disabled={!selectedSlot || loading}
            >
                Continuar con la reserva
            </button>

        </section>

    )
}

export default Availability
