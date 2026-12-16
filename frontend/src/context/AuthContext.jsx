
import { createContext, useContext, useState, useEffect } from 'react'
import { login as loginService, getMe } from '../services/authService'

const AuthContext = createContext(null)

export const AuthProvider = ({ children }) => {

    const [user, setUser] = useState(null)
    const [token, setToken] = useState(null)
    const [loading, setLoading] = useState(true)

    useEffect(() => {

        const restoreSession = async () => {

            const savedToken = localStorage.getItem('token')

            if (!savedToken) {
                setLoading(false)
                return
            }

            try {
                const userData = await getMe(savedToken)

                setToken(savedToken)
                setUser(userData)

            } catch (error) {

                localStorage.removeItem('token')
                setToken(null)
                setUser(null)

            } finally {
                setLoading(false)
            }
        }

        restoreSession()

    }, [])


    const login = async (email, password) => {

        const data = await loginService(email, password)

        localStorage.setItem('token', data.token)

        const userData = await getMe(data.token)

        setToken(data.token)
        setUser(userData)

        return userData
    }


    const logout = () => {

        localStorage.removeItem('token')

        setToken(null)
        setUser(null)
    }

    const isAuthenticated = !!token && !!user

    return (
        <AuthContext.Provider value={{
            user,
            token,
            loading,
            isAuthenticated,
            login,
            logout
        }}>
            {children}
        </AuthContext.Provider>
    )
}

export const useAuth = () => useContext(AuthContext)
