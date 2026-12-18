const AUTH_URL = 'http://localhost:8080/auth'
const USERS_URL = 'http://localhost:8080/users'


export const login = async (email, password) => {

    const response = await fetch(`${AUTH_URL}/login`, {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify({ email, password })
    })

    const data = await response.json()

    if (!response.ok) {
        throw new Error(data.message || 'Error al iniciar sesión')
    }

    return data
}


export const getMe = async (token) => {

    const response = await fetch(`${USERS_URL}/me`, {
        method: 'GET',
        headers: {
            'Authorization': `Bearer ${token}`
        }
    })

    if (!response.ok) {
        if (response.status === 401) {
            throw new Error('SESSION_EXPIRED')
        }

        if (response.status === 403) {
            throw new Error('ACCESS_DENIED')
        }

        throw new Error('No se han podido recuperar los datos del usuario')
    }

    return await response.json()

}


export const register = async (userData) => {

    const response = await fetch(`${AUTH_URL}/register`, {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify(userData)
    });

    if (!response.ok) {

        const responseText = await response.text();

        let responseData = responseText;

        try {
            responseData = JSON.parse(responseText);
        } catch {
        }

        if (response.status === 400 && typeof responseData === 'object' && responseData !== null) {

            const error = new Error('Revisa los campos del formulario');
            error.fieldErrors = responseData;

            throw error;
        }

        const message = typeof responseData === 'string'
            ? responseData
            : responseData.message || 'No se ha podido completar el registro';

        throw new Error(message);
    }

    return true;
};

export const forgotPassword = async (email) => {
    const response = await fetch('http://localhost:8080/auth/forgot-password', {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify({ email })
    })

    if (!response.ok) {
        const errorData = await response.json()
        throw new Error(errorData.message || 'No se ha podido solicitar la recuperación de contraseña')
    }
}


export const resetPassword = async (passwordData) => {

    const response = await fetch('http://localhost:8080/auth/reset-password', {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json'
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

    return await response.text()
}

