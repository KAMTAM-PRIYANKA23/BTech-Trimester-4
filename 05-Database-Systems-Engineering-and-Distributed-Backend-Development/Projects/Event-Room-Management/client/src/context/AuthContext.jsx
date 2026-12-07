import { createContext, useContext, useState, useEffect } from 'react';
import api, { getErrorMessage } from '../services/api';

const AuthContext = createContext(null);

export function AuthProvider({ children }) {
    const [user, setUser] = useState(null);
    const [loading, setLoading] = useState(true);

    useEffect(() => {
        const token = localStorage.getItem('token');
        const savedUser = localStorage.getItem('user');

        if (!token || !savedUser) {
            setLoading(false);
            return;
        }

        const parsedUser = JSON.parse(savedUser);
        setUser(parsedUser);

        const profileEndpoint =
            parsedUser.role === 'admin'
                ? '/admin/admins/me'
                : '/users/me';

        api.get(profileEndpoint)
            .then((res) => {
                const profile = res.data.data;
                const updatedUser = {
                    ...profile,
                    role: parsedUser.role
                };

                localStorage.setItem('user', JSON.stringify(updatedUser));
                setUser(updatedUser);
            })
            .catch(() => {
                localStorage.removeItem('token');
                localStorage.removeItem('user');
                setUser(null);
            })
            .finally(() => setLoading(false));
    }, []);

    async function login(email, password) {
        let res;

        try {
            // First try Admin Service.
            res = await api.post('/admin/auth/login', {
                email,
                password
            });
        } catch (adminError) {
            // If not an admin, try User Service.
            res = await api.post('/auth/login', {
                email,
                password
            });
        }

        const { user, token } = res.data;

        localStorage.setItem('token', token);
        localStorage.setItem('user', JSON.stringify(user));
        setUser(user);

        return user;
    }

    async function register({ name, email, password, department }) {
        const res = await api.post('/auth/register', {
            name,
            email,
            password,
            department
        });

        const { user } = res.data.data;

        localStorage.setItem('user', JSON.stringify(user));
        setUser(user);

        return user;
    }

    function logout() {
        localStorage.removeItem('token');
        localStorage.removeItem('user');
        setUser(null);
    }

    return (
        <AuthContext.Provider
            value={{ user, loading, login, register, logout }}
        >
            {children}
        </AuthContext.Provider>
    );
}

export function useAuth() {
    const context = useContext(AuthContext);

    if (!context) {
        throw new Error('useAuth must be used within an AuthProvider');
    }

    return context;
}

export { getErrorMessage };
