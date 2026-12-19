import API_URL from "./api.js";

export const payBooking = async (id, paymentRequest, token) => {

    const response = await fetch(`${API_URL}/pay/${id}`,
        {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
                Authorization: `Bearer ${token}`
            },
            body: JSON.stringify(paymentRequest)

             }
    )

    if(!response.ok){
        throw new Error("Error al procesar el pago")
    }

    const data = await response.json()

    return data
}