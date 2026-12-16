export const getNotification = async (token) => {
    const response = await fetch(
        'http://localhost:8080/users/notification',
        {
            method: 'GET',
            headers: {
                Authorization: `Bearer ${token}`
            }
        }
    );

    if (!response.ok) {
        throw new Error('No se han podido cargar las notificaciones');
    }

    return await response.json();
};


export const readNotification = async (id, token) => {

    const response = await fetch(
        `http://localhost:8080/users/${id}`,
        {
            method: 'PATCH',
            headers: {
                Authorization: `Bearer ${token}`
            }
        }
    );

    if (!response.ok) {
        throw new Error('No se ha podido eliminar la notificación');
    }
};
