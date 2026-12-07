import { useNavigate } from 'react-router-dom';
import { useAuth } from '../context/AuthContext.jsx';

function Navbar() {
    const { user, logout } = useAuth();
    const navigate = useNavigate();

    function handleLogout() {
        logout();
        navigate('/login');
    }

    return (
        <header className="navbar">
            <div className="navbar-brand">CampusRooms</div>

            <div className="navbar-links">
                {user && (
                    <>
                        <div className="navbar-user">
                            <span className="navbar-user-avatar">
                                {(user.name || 'A').charAt(0).toUpperCase()}
                            </span>

                            <div className="navbar-user-info">
                                <strong>{user.name}</strong>
                                <small>
                                    {user.role === 'admin' ? 'Administrator' : 'Student'}
                                </small>
                            </div>
                        </div>

                        <div className="navbar-divider"></div>

                        <button
                            className="navbar-logout"
                            onClick={handleLogout}
                        >
                            <span>?</span>
                            Logout
                        </button>
                    </>
                )}
            </div>
        </header>
    );
}

export default Navbar;


