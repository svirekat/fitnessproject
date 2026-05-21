import { useState, useEffect } from 'react';
import { getAllExercises, getMuscleGroups } from '../services/api';
import { FaDumbbell, FaStopwatch, FaRoad } from 'react-icons/fa';
import { GiWeightLiftingUp } from 'react-icons/gi';
import { BsStarFill, BsStar } from 'react-icons/bs';

const Exercises = () => {
  const [exercises, setExercises] = useState([]);
  const [allExercises, setAllExercises] = useState([]);
  const [muscleGroups, setMuscleGroups] = useState([]);
  const [selectedMuscle, setSelectedMuscle] = useState('');
  const [selectedType, setSelectedType] = useState('');
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');

  // Загрузка всех упражнений и списка групп мышц при монтировании
  useEffect(() => {
    const fetchData = async () => {
      try {
        const [exercisesRes, musclesRes] = await Promise.all([
          getAllExercises(),
          getMuscleGroups()
        ]);
        setAllExercises(exercisesRes.data);
        setExercises(exercisesRes.data);
        setMuscleGroups(musclesRes.data);
      } catch (err) {
        setError('Не удалось загрузить упражнения');
        console.error(err);
      } finally {
        setLoading(false);
      }
    };
    fetchData();
  }, []);

  // Фильтрация при изменении фильтров
  useEffect(() => {
    let filtered = [...allExercises];
    if (selectedMuscle) {
      // Фильтр по группе мышц (упражнение может иметь несколько групп, ищем хотя бы одну совпадающую)
      filtered = filtered.filter(ex => ex.muscleGroups && ex.muscleGroups.includes(selectedMuscle));
    }
    if (selectedType) {
      filtered = filtered.filter(ex => ex.type === selectedType);
    }
    setExercises(filtered);
  }, [selectedMuscle, selectedType, allExercises]);

  // Сброс фильтров
  const resetFilters = () => {
    setSelectedMuscle('');
    setSelectedType('');
  };

  // Вспомогательная функция для отображения сложности звёздочками
  const renderDifficulty = (difficulty) => {
    if (!difficulty) return '—';
    return '⭐'.repeat(difficulty) + '☆'.repeat(5 - difficulty);
  };

  if (loading) return <div className="text-center mt-5">Загрузка упражнений...</div>;

  return (
    <div className="container mt-4">
      <h2 className="mb-4">Каталог упражнений</h2>

      {error && <div className="alert alert-danger">{error}</div>}

      {/* Панель фильтров */}
      <div className="card mb-4">
        <div className="card-body">
          <div className="row">
            <div className="col-md-5 mb-3">
              <label className="form-label">Группа мышц</label>
              <select
                className="form-select"
                value={selectedMuscle}
                onChange={(e) => setSelectedMuscle(e.target.value)}
              >
                <option value="">Все группы</option>
                {muscleGroups.map(group => (
                  <option key={group} value={group}>{group}</option>
                ))}
              </select>
            </div>
            <div className="col-md-5 mb-3">
              <label className="form-label">Тип упражнения</label>
              <select
                className="form-select"
                value={selectedType}
                onChange={(e) => setSelectedType(e.target.value)}
              >
                <option value="">Все типы</option>
                <option value="REPS">Силовое (повторения)</option>
                <option value="TIME">На время (минуты)</option>
                <option value="DISTANCE">На дистанцию (км)</option>
              </select>
            </div>
            <div className="col-md-2 mb-3 d-flex align-items-end">
              <button className="btn btn-outline-secondary w-100" onClick={resetFilters}>
                Сбросить
              </button>
            </div>
          </div>
        </div>
      </div>

      {/* Список упражнений */}
      {exercises.length === 0 ? (
        <div className="alert alert-info">Нет упражнений, соответствующих фильтрам.</div>
      ) : (
        <div className="row">
          {exercises.map(ex => (
            <div key={ex.id} className="col-md-6 col-lg-4 mb-4">
              <div className="card h-100 shadow-sm">
                <div className="card-body">
                  <h5 className="card-title">{ex.name}</h5>
                  <p className="card-text text-muted" style={{ fontSize: '0.9rem' }}>
                    {ex.description || 'Описание отсутствует'}
                  </p>
                  <ul className="list-unstyled">
                    <li><strong>Тип:</strong> {
                      ex.type === 'REPS' ? <><FaDumbbell className="me-1" /> Силовое</> :
                      ex.type === 'TIME' ? <><FaStopwatch className="me-1" /> На время</> :
                      ex.type === 'DISTANCE' ? <><FaRoad className="me-1" /> На дистанцию</> : ex.type
                    }</li>
                    <li><strong>Сложность:</strong> {renderDifficulty(ex.difficulty)}</li>
                    <li><strong>Группы мышц:</strong> {ex.muscleGroups ? ex.muscleGroups.join(', ') : '—'}</li>
                  </ul>
                </div>
              </div>
            </div>
          ))}
        </div>
      )}
    </div>
  );
};

export default Exercises;