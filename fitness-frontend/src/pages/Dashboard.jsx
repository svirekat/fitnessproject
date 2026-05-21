import { useAuth } from '../contexts/AuthContext';
import { Link } from 'react-router-dom';
import { GiWeightLiftingUp, GiBookCover, GiAchievement } from 'react-icons/gi';

const Dashboard = () => {
  const { user } = useAuth();

  return (
    <div className="container mt-4">
      <div className="bg-light p-5 rounded">
        <h1 className="display-4">Добро пожаловать, {user?.username}!</h1>
        <p className="lead">Контролируйте тренировки, отслеживайте прогресс и получайте достижения.</p>
        <hr className="my-4" />
        <div className="d-flex gap-3 flex-wrap">
          <Link to="/workouts" className="btn btn-primary btn-lg">
            <GiWeightLiftingUp className="me-2" /> Мои тренировки
          </Link>
          <Link to="/exercises" className="btn btn-secondary btn-lg">
            <GiBookCover className="me-2" /> Каталог упражнений
          </Link>
          <Link to="/achievements" className="btn btn-success btn-lg">
            <GiAchievement className="me-2" /> Достижения
          </Link>
        </div>
      </div>
    </div>
  );
};

export default Dashboard;