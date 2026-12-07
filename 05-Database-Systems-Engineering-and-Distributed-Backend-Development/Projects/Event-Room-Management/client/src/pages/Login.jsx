import { useState } from 'react';
import { Link, useNavigate } from 'react-router-dom';
import { useAuth, getErrorMessage } from '../context/AuthContext.jsx';

function Login() {
    const { login } = useAuth();
    const navigate = useNavigate();
    const [email, setEmail] = useState('');
    const [password, setPassword] = useState('');
    const [error, setError] = useState('');
    const [submitting, setSubmitting] = useState(false);

    async function handleSubmit(e) {
        e.preventDefault();
        setError('');
        setSubmitting(true);
        try {
            const user = await login(email, password);
            navigate(user.role === 'admin' ? '/admin' : '/student');
        } catch (err) {
            setError(getErrorMessage(err));
        } finally {
            setSubmitting(false);
        }
    }

    return (
        <div className="login-page">
            <div className="login-background-shape login-shape-one"></div>
            <div className="login-background-shape login-shape-two"></div>
            <div className="login-background-shape login-shape-three"></div>

            <div className="login-shell">

                <div className="login-brand-panel">
                    <div className="login-brand-content">

                        <div className="login-logo">
                            <span>ER</span>
                        </div>

                        <div className="login-eyebrow">
                            CAMPUS MANAGEMENT PLATFORM
                        </div>

                        <h1>
                            Events.
                            <br />
                            Rooms.
                            <br />
                            <span>Organized.</span>
                        </h1>

                        <p>
                            A smarter way to manage campus events,
                            room bookings, registrations and occupancy
                            in one connected system.
                        </p>

                        <div className="login-feature-list">
                            <div className="login-feature">
                                <span className="feature-icon">?</span>
                                <div>
                                    <strong>Smart Event Management</strong>
                                    <small>Create and manage campus events</small>
                                </div>
                            </div>

                            <div className="login-feature">
                                <span className="feature-icon">¦</span>
                                <div>
                                    <strong>Room & Occupancy Tracking</strong>
                                    <small>Monitor rooms and capacity in real time</small>
                                </div>
                            </div>

                            <div className="login-feature">
                                <span className="feature-icon">?</span>
                                <div>
                                    <strong>Centralized Administration</strong>
                                    <small>One platform for students and admins</small>
                                </div>
                            </div>
                        </div>
                    </div>

                    <div className="login-panel-footer">
                        <span>Event & Room Occupancy Management System</span>
                        <span>KLH University</span>
                    </div>
                </div>

                <div className="login-form-panel">
                    <div className="login-form-card">

                        <div className="login-mobile-logo">
                            <div className="login-logo">
                                <span>ER</span>
                            </div>
                        </div>

                        <div className="login-heading">
                            <div className="login-welcome">WELCOME BACK</div>
                            <h2>Sign in to your account</h2>
                            <p>
                                Access your events, rooms and campus activities.
                            </p>
                        </div>

                        {error && (
                            <div className="login-error">
                                <span className="login-error-icon">!</span>
                                <span>{error}</span>
                            </div>
                        )}

                        <form onSubmit={handleSubmit} className="login-form">

                            <div className="login-field">
                                <label htmlFor="email">Email address</label>

                                <div className="login-input-wrapper">
                                    <span className="login-input-icon">@</span>
                                    <input
                                        id="email"
                                        type="email"
                                        value={email}
                                        onChange={(e) => setEmail(e.target.value)}
                                        placeholder="you@college.edu"
                                        required
                                        autoFocus
                                    />
                                </div>
                            </div>

                            <div className="login-field">
                                <label htmlFor="password">Password</label>

                                <div className="login-input-wrapper">
                                    <span className="login-input-icon">?</span>
                                    <input
                                        id="password"
                                        type="password"
                                        value={password}
                                        onChange={(e) => setPassword(e.target.value)}
                                        placeholder="Enter your password"
                                        required
                                    />
                                </div>
                            </div>

                            <button
                                type="submit"
                                className="login-submit"
                                disabled={submitting}
                            >
                                <span>
                                    {submitting ? 'Signing you in...' : 'Sign in'}
                                </span>

                                {!submitting && (
                                    <span className="login-arrow">?</span>
                                )}
                            </button>
                        </form>

                        <div className="login-divider">
                            <span>NEW TO THE PLATFORM?</span>
                        </div>

                        <Link to="/register" className="login-register">
                            Create your account
                            <span>?</span>
                        </Link>

                        <div className="login-security">
                            <span>?</span>
                            Secure campus access
                        </div>

                    </div>
                </div>

            </div>
        </div>
    );
}

export default Login;
