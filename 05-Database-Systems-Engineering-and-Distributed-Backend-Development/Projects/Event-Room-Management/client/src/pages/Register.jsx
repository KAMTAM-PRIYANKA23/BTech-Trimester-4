import { useState } from 'react';
import { Link, useNavigate } from 'react-router-dom';
import { useAuth, getErrorMessage } from '../context/AuthContext.jsx';

function Register() {
    const { register } = useAuth();
    const navigate = useNavigate();
    const [form, setForm] = useState({ name: '', email: '', password: '', department: '' });
    const [error, setError] = useState('');
    const [submitting, setSubmitting] = useState(false);

    function updateField(field, value) {
        setForm((prev) => ({ ...prev, [field]: value }));
    }

    async function handleSubmit(e) {
        e.preventDefault();
        setError('');
        setSubmitting(true);
        try {
            await register(form);
            navigate('/student');
        } catch (err) {
            setError(getErrorMessage(err));
        } finally {
            setSubmitting(false);
        }
    }

    return (
        <div className="register-page">
            <div className="register-background-shape register-shape-one"></div>
            <div className="register-background-shape register-shape-two"></div>

            <div className="register-shell">

                <div className="register-brand-panel">

                    <div className="register-brand-content">

                        <div className="login-logo">
                            <span>ER</span>
                        </div>

                        <div className="register-eyebrow">
                            JOIN THE CAMPUS PLATFORM
                        </div>

                        <h1>
                            Your campus.
                            <br />
                            Your events.
                            <br />
                            <span>One place.</span>
                        </h1>

                        <p>
                            Create your student account and stay connected
                            with campus events, registrations and room
                            availability.
                        </p>

                        <div className="register-benefits">

                            <div className="register-benefit">
                                <span>?</span>
                                <div>
                                    <strong>Discover Events</strong>
                                    <small>Find upcoming campus activities</small>
                                </div>
                            </div>

                            <div className="register-benefit">
                                <span>¦</span>
                                <div>
                                    <strong>Check Room Availability</strong>
                                    <small>View available rooms and schedules</small>
                                </div>
                            </div>

                            <div className="register-benefit">
                                <span>?</span>
                                <div>
                                    <strong>Manage Registrations</strong>
                                    <small>Keep your event registrations organized</small>
                                </div>
                            </div>

                        </div>

                    </div>

                    <div className="register-panel-footer">
                        <span>Event & Room Occupancy Management System</span>
                        <span>KLH University</span>
                    </div>

                </div>

                <div className="register-form-panel">

                    <div className="register-form-card">

                        <div className="register-mobile-logo">
                            <div className="login-logo">
                                <span>ER</span>
                            </div>
                        </div>

                        <div className="register-heading">
                            <div className="register-welcome">
                                GET STARTED
                            </div>

                            <h2>Create your account</h2>

                            <p>
                                Register as a student to access campus events
                                and room availability.
                            </p>
                        </div>

                        {error && (
                            <div className="login-error">
                                <span className="login-error-icon">!</span>
                                <span>{error}</span>
                            </div>
                        )}

                        <form onSubmit={handleSubmit} className="register-form">

                            <div className="register-field">
                                <label htmlFor="name">Full name</label>

                                <div className="register-input-wrapper">
                                    <span className="register-input-icon">?</span>

                                    <input
                                        id="name"
                                        type="text"
                                        value={form.name}
                                        onChange={(e) => updateField('name', e.target.value)}
                                        placeholder="Enter your full name"
                                        required
                                        autoFocus
                                    />
                                </div>
                            </div>

                            <div className="register-field">
                                <label htmlFor="email">Email address</label>

                                <div className="register-input-wrapper">
                                    <span className="register-input-icon">@</span>

                                    <input
                                        id="email"
                                        type="email"
                                        value={form.email}
                                        onChange={(e) => updateField('email', e.target.value)}
                                        placeholder="you@college.edu"
                                        required
                                    />
                                </div>
                            </div>

                            <div className="register-field">
                                <label htmlFor="department">
                                    Department
                                    <span className="optional-label">Optional</span>
                                </label>

                                <div className="register-input-wrapper">
                                    <span className="register-input-icon">?</span>

                                    <input
                                        id="department"
                                        type="text"
                                        placeholder="e.g. Computer Science"
                                        value={form.department}
                                        onChange={(e) => updateField('department', e.target.value)}
                                    />
                                </div>
                            </div>

                            <div className="register-field">
                                <label htmlFor="password">Password</label>

                                <div className="register-input-wrapper">
                                    <span className="register-input-icon">?</span>

                                    <input
                                        id="password"
                                        type="password"
                                        value={form.password}
                                        onChange={(e) => updateField('password', e.target.value)}
                                        placeholder="Create a password"
                                        required
                                        minLength={6}
                                    />
                                </div>

                                <div className="password-hint">
                                    Minimum 6 characters
                                </div>
                            </div>

                            <button
                                type="submit"
                                className="register-submit"
                                disabled={submitting}
                            >
                                <span>
                                    {submitting ? 'Creating account...' : 'Create account'}
                                </span>

                                {!submitting && (
                                    <span className="register-arrow">?</span>
                                )}
                            </button>

                        </form>

                        <div className="register-divider">
                            <span>ALREADY REGISTERED?</span>
                        </div>

                        <Link to="/login" className="register-login">
                            Sign in to your account
                            <span>?</span>
                        </Link>

                        <div className="register-security">
                            <span>?</span>
                            Secure student registration
                        </div>

                    </div>

                </div>

            </div>
        </div>
    );
}

export default Register;
