import { NavLink, useNavigate } from 'react-router-dom';
import { useAuth } from '../contexts/AuthContext';
import { FaHome, FaDumbbell, FaBookOpen, FaTrophy, FaUser } from 'react-icons/fa';

const Navbar = () => {
  const { user, logout } = useAuth();
  const navigate = useNavigate();

  const handleLogout = async () => {
    await logout();
    navigate('/login');
  };

  if (!user) return null;

  return (
    <nav className="navbar navbar-expand-lg navbar-dark bg-dark">
      <div className="container">
        <NavLink className="navbar-brand" to="/">Fitness Tracker</NavLink>
        <button className="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
          <span className="navbar-toggler-icon"></span>
        </button>
        <div className="collapse navbar-collapse" id="navbarNav">
          <ul className="navbar-nav me-auto">
            <li className="nav-item">
              <NavLink className="nav-link" to="/">
                <FaHome className="me-1" /> Главная
              </NavLink>
            </li>
            <li className="nav-item">
              <NavLink className="nav-link" to="/workouts">
                <FaDumbbell className="me-1" /> Тренировки
              </NavLink>
            </li>
            <li className="nav-item">
              <NavLink className="nav-link" to="/exercises">
                <FaBookOpen className="me-1" /> Упражнения
              </NavLink>
            </li>
            <li className="nav-item">
              <NavLink className="nav-link" to="/achievements">
                <FaTrophy className="me-1" /> Достижения
              </NavLink>
            </li>
            <li className="nav-item">
              <NavLink className="nav-link" to="/profile">
                <FaUser className="me-1" /> Профиль
              </NavLink>
            </li>
          </ul>
          <span className="navbar-text me-3">Привет, {user.username}!</span>
          <button className="btn btn-outline-light" onClick={handleLogout}>Выйти</button>
        </div>
      </div>
    </nav>
  );
};

export default Navbar;