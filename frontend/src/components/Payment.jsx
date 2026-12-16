
import { useState } from "react";
import { payBooking } from "../services/paymentService.js";
import { CreditCard, LockKeyhole } from "lucide-react";
import "./Payment.css";

function Payment({ bookingId, token, onPaymentSuccess, onCancel }) {

    const [cardNumber, setCardNumber] = useState('');
    const [expirationDate, setExpirationDate] = useState('');
    const [cvv, setCvv] = useState('');

    const [loading, setLoading] = useState(false);
    const [error, setError] = useState(null);

    async function handlePayment(e) {
        e.preventDefault();

        if (!cardNumber || !expirationDate || !cvv) {
            setError('Debes completar todos los campos');
            return;
        }

        const paymentRequest = {
            cardNumber,
            expirationDate: `${expirationDate}-01`,
            cvv
        };

        try {
            setLoading(true);
            setError(null);

            const data = await payBooking(bookingId, paymentRequest, token);

            if (data.payState === 'COMPLETED') {
                onPaymentSuccess(data);
            } else {
                setError('El pago no se ha podido completar. Inténtalo de nuevo.');
            }

        } catch (error) {
            setError(error.message || 'No se ha podido procesar el pago');
        } finally {
            setLoading(false);
        }
    }

    return (
        <section className="payment-container">

            <div className="payment-header">
                <div className="payment-icon">
                    <CreditCard size={28} />
                </div>

                <h2>Completa tu pago</h2>

                <p>
                    Introduce los datos de tu tarjeta para confirmar la reserva.
                </p>
            </div>

            {error && (
                <div className="payment-error">
                    {error}
                </div>
            )}

            <form onSubmit={handlePayment}>

                <div className="payment-field">
                    <label htmlFor="cardNumber">Número de tarjeta</label>

                    <input
                        type="text"
                        id="cardNumber"
                        value={cardNumber}
                        onChange={e => setCardNumber(e.target.value.replace(/\D/g, ''))}
                        placeholder="1234567812345678"
                        maxLength={16}
                        inputMode="numeric"
                        required
                    />
                </div>

                <div className="payment-row">

                    <div className="payment-field">
                        <label htmlFor="expirationDate">Fecha de caducidad</label>

                        <input
                            type="month"
                            id="expirationDate"
                            value={expirationDate}
                            onChange={e => setExpirationDate(e.target.value)}
                            required
                        />
                    </div>

                    <div className="payment-field">
                        <label htmlFor="cvv">CVV</label>

                        <input
                            type="password"
                            id="cvv"
                            value={cvv}
                            onChange={e => setCvv(e.target.value.replace(/\D/g, ''))}
                            placeholder="123"
                            maxLength={3}
                            inputMode="numeric"
                            required
                        />
                    </div>

                </div>

                <button
                    className="payment-button"
                    type="submit"
                    disabled={loading}
                >
                    {loading ? 'Procesando pago...' : 'Pagar'}
                </button>

                <button
                    type="button"
                    className="payment-cancel-button"
                    onClick={onCancel}
                    disabled={loading}
                >
                    Cancelar
                </button>

            </form>

            <div className="payment-security">
                <LockKeyhole size={15} />
                <span>Pago seguro</span>
            </div>

        </section>
    );
}

export default Payment;
