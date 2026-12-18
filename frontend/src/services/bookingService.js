export const createBooking = async (facilityId, bookingRequest, token) => {

    const response = await fetch(
        `http://localhost:8080/booking/${facilityId}`,
        {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
                Authorization: `Bearer ${token}`
            },
            body: JSON.stringify(bookingRequest)
        }
    )

    if (!response.ok) {
        throw new Error('No se ha podido crear la reserva')
    }

    const id = await response.json()

    return id
}

export const getMyBookings = async (token) =>{


    const response = await fetch(
        `http://localhost:8080/users/booking`,
        {
            method: 'GET',
            headers: {
                Authorization: `Bearer ${token}`,
            }

        }
    )

    if (!response.ok){
        throw new Error('No se ha podido cargar las reservas')
    }

    const data = await response.json()

    return data
}


export const cancelBooking = async (bookingId, message, token) => {

    const response = await fetch(
        `http://localhost:8080/users/${bookingId}/cancel`,
        {
            method: 'PATCH',
            headers: {
                'Content-Type': 'application/json',
                Authorization: `Bearer ${token}`
            },
            body: JSON.stringify({
                message: message
            })
        }
    )

    if (!response.ok) {
        throw new Error('No se ha podido cancelar la reserva')
    }
}


export const getBookingsToAssess = async (token) => {
    const response = await fetch(
        'http://localhost:8080/users/booking/to-assess',
        {
            method: 'GET',
            headers: {
                Authorization: `Bearer ${token}`
            }
        }
    );

    if (!response.ok) {
        throw new Error('No se han podido cargar las reservas pendientes de valoración');
    }

    return await response.json();
};


export const assessBooking = async (bookingId, assessment, token) => {
    const response = await fetch(
        `http://localhost:8080/users/${bookingId}/assess`,
        {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
                Authorization: `Bearer ${token}`
            },
            body: JSON.stringify(assessment)
        }
    );

    if (!response.ok) {
        throw new Error('No se ha podido enviar la valoración');
    }
};

export const getOwnerFacilities = async (token) => {
    const response = await fetch(
        'http://localhost:8080/owner',
        {
            method: 'GET',
            headers: {
                Authorization: `Bearer ${token}`
            }
        }
    );

    if (!response.ok) {
        throw new Error('No se han podido cargar tus instalaciones');
    }

    return await response.json();
};

export const getMyOwnerBooking = async (token) => {
    const response = await fetch(
        'http://localhost:8080/owner/booking',
        {
            method: 'GET',
            headers : {
                Authorization: `Bearer ${token}`
            }
        }
    );

    if (!response.ok) {
        throw new Error('No se han podido cargar las reservas de la instalación');
    }

    return await response.json();
}

export const cancelOwnerBooking = async (bookingId, message, token) => {
    const response = await fetch(
        `http://localhost:8080/owner/${bookingId}`,
        {
            method: 'PATCH',
            headers: {
                'Content-Type': 'application/json',
                Authorization: `Bearer ${token}`
            },
            body: JSON.stringify({
                message: message
            })
        }
    );

    if (!response.ok) {
        throw new Error('No se ha podido cancelar la reserva');
    }
};



export const createSportFacility = async (facilityData, photos, token) => {
    const formData = new FormData();

    formData.append(
        "data",
        new Blob([JSON.stringify(facilityData)], {
            type: "application/json"
        })
    );

    photos.forEach(photo => {
        formData.append("photo", photo);
    });

    const response = await fetch("http://localhost:8080/facility", {
        method: "POST",
        headers: {
            Authorization: `Bearer ${token}`
        },
        body: formData
    });

    if (!response.ok) {
        const contentType = response.headers.get("content-type");
        let errorData;

        if (contentType?.includes("application/json")) {
            errorData = await response.json();
        } else {
            errorData = await response.text();
        }

        const error = new Error("No se ha podido crear la instalación");
        error.validationErrors = errorData;

        throw error;
    }
};


export const getFacilityById = async (facilityId) => {

    const response = await fetch(`http://localhost:8080/search/${facilityId}`);

    if (!response.ok) {
        throw new Error("No se ha podido cargar la instalación");
    }

    return await response.json();
};


export const updateSportFacility = async (facilityId, facilityData, photos, token) => {

    const formData = new FormData();

    formData.append(
        "data",
        new Blob([JSON.stringify(facilityData)], {
            type: "application/json"
        })
    );

    photos.forEach(photo => {
        formData.append("photo", photo);
    });

    const response = await fetch(`http://localhost:8080/facility/${facilityId}`, {
        method: "PATCH",
        headers: {
            Authorization: `Bearer ${token}`
        },
        body: formData
    });

    if (!response.ok) {
        throw new Error("No se ha podido actualizar la instalación");
    }
};


export const getBlockSlots = async (facilityId, token) => {

    const response = await fetch(`http://localhost:8080/facility/${facilityId}/block-slots`, {
        headers: {
            Authorization: `Bearer ${token}`
        }
    });

    if (!response.ok) {
        throw new Error("No se han podido cargar los bloqueos");
    }

    return await response.json();
};


export const createBlockSlot = async (facilityId, blockData, token) => {

    const response = await fetch(`http://localhost:8080/facility/${facilityId}/block-slot`, {
        method: "POST",
        headers: {
            "Content-Type": "application/json",
            Authorization: `Bearer ${token}`
        },
        body: JSON.stringify(blockData)
    });

    if (!response.ok) {
        throw new Error("No se ha podido crear el bloqueo temporal");
    }
};


export const deleteBlockSlot = async (facilityId, blockId, token) => {

    const response = await fetch(`http://localhost:8080/facility/${facilityId}/block-slots/${blockId}`, {
        method: "DELETE",
        headers: {
            Authorization: `Bearer ${token}`
        }
    });

    if (!response.ok) {
        throw new Error("No se ha podido eliminar el bloqueo temporal");
    }
};

export const deleteSportFacility = async (facilityId, token) => {
    const response = await fetch(`http://localhost:8080/facility/${facilityId}`, {
        method: "DELETE",
        headers: {
            Authorization: `Bearer ${token}`
        }
    });

    if (!response.ok) {
        const contentType = response.headers.get("content-type");
        let errorMessage = "No se ha podido eliminar la instalación";

        if (contentType?.includes("application/json")) {
            const errorData = await response.json();
            errorMessage = errorData.message || errorData.error || errorMessage;
        } else {
            const errorData = await response.text();
            if (errorData) {
                errorMessage = errorData;
            }
        }

        throw new Error(errorMessage);
    }
};
