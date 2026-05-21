import { useState, useEffect } from 'react';
import { useParams, useNavigate } from 'react-router-dom';
import { useAuth } from '../contexts/AuthContext';
import { createWorkout, updateWorkout, getWorkoutById, getAllExercises } from '../services/api';
import { useAchievements } from '../contexts/AchievementsContext';
import { FiPlus, FiTrash2, FiSave, FiX } from 'react-icons/fi';

const WorkoutForm = () => {
  const { id } = useParams();
  const navigate = useNavigate();
  const { user } = useAuth();
  const { refresh } = useAchievements();
  
  const [formData, setFormData] = useState({
    title: '',
    description: '',
    workoutDate: '',
    location: '',
    isCompleted: false,
  });
  const [exercises, setExercises] = useState([]);
  const [allExercises, setAllExercises] = useState([]);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState('');
  
  // Для добавления нового упражнения
  const [newExercise, setNewExercise] = useState({
    exerciseId: '',
    weightKg: '',
    setsCount: '',
    repsCount: '',
    durationMinutes: '',
    distanceKm: '',
  });

  useEffect(() => {
  // Загрузка списка всех упражнений для выпадающего списка 
    const fetchExercises = async () => {
      try {
        const res = await getAllExercises();
        setAllExercises(res.data);
      } catch (err) {
        console.error(err);
      }
    };
    fetchExercises();

    // Если есть id тренировки — загружаем её для редактирования
    if (id) {
      const loadWorkout = async () => {
        try {
          const response = await getWorkoutById(user.id, id);
          const w = response.data;
          console.log('🔍 Загружена тренировка:', w);
          console.log('🔍 Упражнения (raw):', w.exercises);
          const dateLocal = new Date(w.workoutDate).toISOString().slice(0, 16);
          setFormData({
            title: w.title,
            description: w.description || '',
            workoutDate: dateLocal,
            location: w.location || '',
            isCompleted: w.isCompleted,
          });

          // ⭐ ВАЖНО: загружаем упражнения из поля exercises
          if (w.exercises && Array.isArray(w.exercises)) {
            console.log('Raw exercises from server:', w.exercises);
            const mapped = w.exercises.map(ex => ({
              exerciseId: ex.exerciseId,
              exerciseName: ex.exerciseName,
              type: ex.exerciseType,
              weightKg: ex.weightKg,
              setsCount: ex.setsCount,
              repsCount: ex.repsCount,
              durationMinutes: ex.durationMinutes,
              distanceKm: ex.distanceKm,
            }));
            console.log('🔍 Маппинг упражнений:', mapped);
            setExercises(mapped);
          }
        } catch (err) {
          setError('Ошибка загрузки тренировки');
        }
      };
      loadWorkout();
    }
  }, [id, user.id]);

  const handleFormChange = (e) => {
    const { name, value, type, checked } = e.target;
    setFormData(prev => ({
      ...prev,
      [name]: type === 'checkbox' ? checked : value,
    }));
  };

  const handleNewExerciseChange = (e) => {
    const { name, value } = e.target;
    setNewExercise(prev => ({ ...prev, [name]: value }));
  };

  const addExercise = () => {
    if (!newExercise.exerciseId) {
      alert('Выберите упражнение');
      return;
    }
    const selected = allExercises.find(ex => ex.id === parseInt(newExercise.exerciseId));
    if (!selected) return;
    
    const exerciseToAdd = {
      exerciseId: selected.id,
      exerciseName: selected.name,
      type: selected.type,
      weightKg: newExercise.weightKg ? parseFloat(newExercise.weightKg) : null,
      setsCount: newExercise.setsCount ? parseInt(newExercise.setsCount) : null,
      repsCount: newExercise.repsCount ? parseInt(newExercise.repsCount) : null,
      durationMinutes: newExercise.durationMinutes ? parseInt(newExercise.durationMinutes) : null,
      distanceKm: newExercise.distanceKm ? parseFloat(newExercise.distanceKm) : null,
    };
    setExercises([...exercises, exerciseToAdd]);
    // Сбросить форму добавления
    setNewExercise({
      exerciseId: '',
      weightKg: '',
      setsCount: '',
      repsCount: '',
      durationMinutes: '',
      distanceKm: '',
    });
  };

  const removeExercise = (index) => {
    setExercises(exercises.filter((_, i) => i !== index));
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setLoading(true);
    setError('');
    try {
      const payload = {
        ...formData,
        exercises: exercises.map(ex => ({
          exerciseId: ex.exerciseId,
          weightKg: ex.weightKg,
          setsCount: ex.setsCount,
          repsCount: ex.repsCount,
          durationMinutes: ex.durationMinutes,
          distanceKm: ex.distanceKm,
        })),
      };
      if (id) {
        await updateWorkout(user.id, id, payload);
      } else {
        await createWorkout(user.id, payload);
      }
      await refresh(user.id);
      navigate('/workouts');
    } catch (err) {
      setError('Ошибка сохранения тренировки');
    } finally {
      setLoading(false);
    }
  };

  const selectedExerciseType = newExercise.exerciseId
    ? allExercises.find(ex => ex.id === parseInt(newExercise.exerciseId))?.type
    : null;

  return (
    <div className="container mt-4" style={{ maxWidth: '800px' }}>
      <div className="card shadow">
        <div className="card-header bg-primary text-white">
          <h3>{id ? 'Редактировать тренировку' : 'Новая тренировка'}</h3>
        </div>
        <div className="card-body">
          {error && <div className="alert alert-danger">{error}</div>}
          <form onSubmit={handleSubmit}>
            {/* Поля тренировки */}
            <div className="mb-3">
              <label className="form-label">Название *</label>
              <input type="text" name="title" className="form-control" value={formData.title} onChange={handleFormChange} required />
            </div>
            <div className="mb-3">
              <label className="form-label">Описание</label>
              <textarea name="description" className="form-control" rows="2" value={formData.description} onChange={handleFormChange} />
            </div>
            <div className="mb-3">
              <label className="form-label">Дата и время *</label>
              <input type="datetime-local" name="workoutDate" className="form-control" value={formData.workoutDate} onChange={handleFormChange} required />
            </div>
            <div className="mb-3">
              <label className="form-label">Место</label>
              <input type="text" name="location" className="form-control" value={formData.location} onChange={handleFormChange} />
            </div>
            <div className="mb-3 form-check">
              <input type="checkbox" name="isCompleted" className="form-check-input" checked={formData.isCompleted} onChange={handleFormChange} />
              <label className="form-check-label">Тренировка завершена</label>
            </div>

            {/* Блок упражнений */}
            <h5 className="mt-4">Упражнения</h5>
            <div className="border p-3 rounded mb-3">
              <div className="row">
                <div className="col-md-4 mb-2">
                  <label className="form-label">Упражнение</label>
                  <select className="form-select" name="exerciseId" value={newExercise.exerciseId} onChange={handleNewExerciseChange}>
                    <option value="">Выберите...</option>
                    {allExercises.map(ex => (
                      <option key={ex.id} value={ex.id}>{ex.name}</option>
                    ))}
                  </select>
                </div>
                {selectedExerciseType === 'REPS' && (
                  <>
                    <div className="col-md-2 mb-2">
                      <label className="form-label">Вес (кг)</label>
                      <input type="number" step="0.5" name="weightKg" className="form-control" value={newExercise.weightKg} onChange={handleNewExerciseChange} />
                    </div>
                    <div className="col-md-2 mb-2">
                      <label className="form-label">Подходы</label>
                      <input type="number" name="setsCount" className="form-control" value={newExercise.setsCount} onChange={handleNewExerciseChange} />
                    </div>
                    <div className="col-md-2 mb-2">
                      <label className="form-label">Повторения</label>
                      <input type="number" name="repsCount" className="form-control" value={newExercise.repsCount} onChange={handleNewExerciseChange} />
                    </div>
                  </>
                )}
                {selectedExerciseType === 'TIME' && (
                  <div className="col-md-3 mb-2">
                    <label className="form-label">Длительность (мин)</label>
                    <input type="number" name="durationMinutes" className="form-control" value={newExercise.durationMinutes} onChange={handleNewExerciseChange} />
                  </div>
                )}
                {selectedExerciseType === 'DISTANCE' && (
                  <div className="col-md-3 mb-2">
                    <label className="form-label">Дистанция (км)</label>
                    <input type="number" step="0.1" name="distanceKm" className="form-control" value={newExercise.distanceKm} onChange={handleNewExerciseChange} />
                  </div>
                )}
                <div className="col-md-2 mb-2 d-flex align-items-end">
                  <button type="button" className="btn btn-success w-100" onClick={addExercise}>
                    <FiPlus className="me-1" /> Добавить
                  </button>
                </div>
              </div>
            </div>

            {exercises.length > 0 && (
              <ul className="list-group mb-3">
                {exercises.map((ex, idx) => (
                  <li key={idx} className="list-group-item d-flex justify-content-between align-items-center">
                    <div>
                      <strong>{ex.exerciseName}</strong>
                      {ex.type === 'REPS' && (
                        <span className="text-muted ms-2">
                          {ex.setsCount} x {ex.repsCount} {ex.weightKg ? `x ${ex.weightKg} кг` : ''}
                        </span>
                      )}
                      {ex.type === 'TIME' && (
                        <span className="text-muted ms-2">{ex.durationMinutes} мин</span>
                      )}
                      {ex.type === 'DISTANCE' && (
                        <span className="text-muted ms-2">{ex.distanceKm} км</span>
                      )}
                    </div>
                    <button type="button" className="btn btn-sm btn-danger" onClick={() => removeExercise(idx)}>
                      <FiTrash2 />
                    </button>
                  </li>
                ))}
              </ul>
            )}

            <div className="mt-3">
              <button type="submit" className="btn btn-primary" disabled={loading}>
                <FiSave className="me-1" /> {loading ? 'Сохранение...' : 'Сохранить тренировку'}
              </button>
              <button type="button" className="btn btn-secondary ms-2" onClick={() => navigate('/workouts')}>
                <FiX className="me-1" /> Отмена
              </button>
            </div>
          </form>
        </div>
      </div>
    </div>
  );
};

export default WorkoutForm;