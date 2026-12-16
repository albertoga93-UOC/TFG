export const deleteProfile = async (token) => {
    const response = await fetch("http://localhost:8080/users/delete", {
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
    const response = await fetch("http://localhost:8080/users/me", {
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
