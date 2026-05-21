import { useEffect, useState } from 'react';
import { useAuth } from '../contexts/AuthContext';
import { getWorkouts, deleteWorkout, completeWorkout } from '../services/api';
import { Link } from 'react-router-dom';
import { useAchievements } from '../contexts/AchievementsContext';
import { FiPlus, FiEdit, FiCheck, FiTrash2, FiEye } from 'react-icons/fi';

const Workouts = () => {
  const { user } = useAuth();
  const { refresh } = useAchievements();
  const [workouts, setWorkouts] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');

  const fetchWorkouts = async () => {
    try {
      const response = await getWorkouts(user.id);
      setWorkouts(response.data);
    } catch (err) {
      setError('Не удалось загрузить тренировки');
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    if (user) fetchWorkouts();
  }, [user]);

  const handleDelete = async (workoutId) => {
    if (window.confirm('Удалить тренировку?')) {
      try {
        await deleteWorkout(user.id, workoutId);
        fetchWorkouts();
      } catch (err) {
        alert('Ошибка удаления');
      }
    }
  };

const handleComplete = async (workoutId) => {
  try {
    await completeWorkout(user.id, workoutId);
    fetchWorkouts(); // обновляем список
    await refresh(user.id);
  } catch (err) {
    console.error('Ошибка отметки выполнения:', err);
    let errorMsg = 'Ошибка отметки выполнения';
    if (err.response) {
      errorMsg = `Ошибка ${err.response.status}: ${err.response.data?.error || err.response.statusText}`;
    } else if (err.request) {
      errorMsg = 'Сервер не отвечает. Проверьте соединение.';
    }
    alert(errorMsg);
  }
};

  const upcoming = workouts.filter(w => !w.isCompleted).sort((a,b) => new Date(a.workoutDate) - new Date(b.workoutDate));
  const completed = workouts.filter(w => w.isCompleted).sort((a,b) => new Date(b.workoutDate) - new Date(a.workoutDate));

  if (loading) return <div className="text-center mt-5">Загрузка...</div>;

  return (
    <div className="container mt-4">
      <div className="d-flex justify-content-between align-items-center mb-4 flex-wrap">
        <h2>Мои тренировки</h2>
        <Link to="/workouts/new" className="btn btn-success">
          <FiPlus className="me-1" /> Новая тренировка
        </Link>
      </div>

      {error && <div className="alert alert-danger">{error}</div>}

      <h4>Предстоящие</h4>
      {upcoming.length === 0 && <p>Нет предстоящих тренировок.</p>}
      <div className="row">
        {upcoming.map(w => (
          <div key={w.id} className="col-md-6 mb-3">
            <div className="card">
              <div className="card-body">
                <h5 className="card-title">{w.title}</h5>
                <p className="card-text">{w.description || 'Нет описания'}</p>
                <p><strong>Дата:</strong> {new Date(w.workoutDate).toLocaleString()}</p>
                {w.location && <p><strong>Место:</strong> {w.location}</p>}
                <div className="d-flex gap-2 flex-wrap">
                  <Link to={`/workouts/${w.id}`} className="btn btn-sm btn-primary">
                    <FiEdit className="me-1" /> Редактировать
                  </Link>
                  <button onClick={() => handleComplete(w.id)} className="btn btn-sm btn-success">
                    <FiCheck className="me-1" /> Выполнено
                  </button>
                  <button onClick={() => handleDelete(w.id)} className="btn btn-sm btn-danger">
                    <FiTrash2 className="me-1" /> Удалить
                  </button>
                </div>
              </div>
            </div>
          </div>
        ))}
      </div>

      <h4 className="mt-4">Завершённые</h4>
      {completed.length === 0 && <p>Нет завершённых тренировок.</p>}
      <div className="row">
        {completed.map(w => (
          <div key={w.id} className="col-md-6 mb-3">
            <div className="card bg-light">
              <div className="card-body">
                <h5 className="card-title">{w.title}</h5>
                <p className="card-text">{w.description}</p>
                <p><strong>Дата:</strong> {new Date(w.workoutDate).toLocaleString()}</p>
                <Link to={`/workouts/${w.id}`} className="btn btn-sm btn-outline-primary">
                  <FiEye className="me-1" /> Просмотр
                </Link>
              </div>
            </div>
          </div>
        ))}
      </div>
    </div>
  );
};

export default Workouts;