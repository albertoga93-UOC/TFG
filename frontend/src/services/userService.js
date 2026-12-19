import API_URL from "./api.js";

export const deleteProfile = async (token) => {
    const response = await fetch(`${API_URL}/users/delete`, {
        method: "PATCH",
        headers: {
            Authorization: `Bearer ${token}`
        }
    });

    if (!response.ok) {
        const errorMessage = await response.text();
        throw new Error(errorMessage || "No se ha podido eliminar la cuenta.");
    }
};



export const updateProfile = async (profileData, token) => {
    const response = await fetch(`${API_URL}/users/me`, {
        method: "PATCH",
        headers: {
            "Content-Type": "application/json",
            Authorization: `Bearer ${token}`
        },
        body: JSON.stringify(profileData)
    });

    if (!response.ok) {
        const errorMessage = await response.text();
        throw new Error(errorMessage || "No se ha podido actualizar el perfil.");
    }
};

export const updatePassword = async (passwordData, token) => {
    const response = await fetch(`${API_URL}/users/me/password`, {
        method: 'PATCH',
        headers: {
            'Content-Type': 'application/json',
            Authorization: `Bearer ${token}`
        },
        body: JSON.stringify(passwordData)
    })

    if (!response.ok) {
        const contentType = response.headers.get('content-type')
        let errorMessage = 'No se ha podido cambiar la contraseña'

        if (contentType?.includes('application/json')) {
            const errorData = await response.json()
            errorMessage = errorData.message || errorData.error || errorMessage
        } else {
            const errorData = await response.text()
            if (errorData) errorMessage = errorData
        }

        throw new Error(errorMessage)
    }
}
