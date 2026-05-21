import { useEffect } from 'react';
import { useAuth } from '../contexts/AuthContext';
import { useAchievements } from '../contexts/AchievementsContext';

const Achievements = () => {
  const { user } = useAuth();
  const { summary, stats, loading, error, refresh } = useAchievements();

  useEffect(() => {
    if (user) refresh(user.id);
  }, [user, refresh]);

  if (loading) return <div className="text-center mt-5">Загрузка достижений...</div>;
  if (error) return <div className="alert alert-danger mt-4">{error}</div>;
  if (!summary) return null;

  // Общая статистика
  const total = summary.totalAchievements || 0;
  const earned = summary.earnedAchievements || 0;
  const percent = total === 0 ? 0 : Math.round((earned / total) * 100);

  return (
    <div className="container mt-4">
      <h2 className="mb-4">Мои достижения</h2>

      {/* Общий прогресс */}
      <div className="card mb-4">
        <div className="card-body">
          <h5 className="card-title">Общий прогресс</h5>
          <div className="d-flex justify-content-between mb-1">
            <span>Получено: {earned} из {total}</span>
            <span>{percent}%</span>
          </div>
          <div className="progress mb-3">
            <div
              className="progress-bar bg-success"
              role="progressbar"
              style={{ width: `${percent}%` }}
              aria-valuenow={percent}
              aria-valuemin="0"
              aria-valuemax="100"
            />
          </div>
          {stats && (
            <p className="text-muted small">
              Процент выполнения: {stats.completionRate?.toFixed(1)}%
            </p>
          )}
        </div>
      </div>

      {/* Категории */}
      {summary.categories && summary.categories.map(cat => {
        const catPercent = cat.total === 0 ? 0 : Math.round((cat.earned / cat.total) * 100);
        return (
          <div key={cat.category} className="card mb-4">
            <div className="card-header bg-light">
              <h5 className="mb-0">{translateCategory(cat.category)}</h5>
            </div>
            <div className="card-body">
              <div className="d-flex justify-content-between mb-1">
                <span>Выполнено: {cat.earned} из {cat.total}</span>
                <span>{catPercent}%</span>
              </div>
              <div className="progress mb-3">
                <div
                  className="progress-bar bg-info"
                  role="progressbar"
                  style={{ width: `${catPercent}%` }}
                />
              </div>

              {/* Список достижений в категории (используем DTO-поля) */}
              {cat.achievements && cat.achievements.length > 0 && (
                <ul className="list-group list-group-flush">
                  {cat.achievements.map(ua => (
                    <li key={ua.id} className={`list-group-item d-flex justify-content-between align-items-center ${ua.isEarned ? 'bg-light' : ''}`}>
                      <div>
                        <strong>{ua.achievementTitle || 'Без названия'}</strong>
                        <br />
                        <small className="text-muted">{ua.achievementDescription || 'Описание отсутствует'}</small>
                        {!ua.isEarned && ua.progressValue !== undefined && ua.targetValue && (
                          <div className="mt-1">
                            <small className="text-secondary">
                              Прогресс: {ua.progressValue} / {ua.targetValue}
                            </small>
                            <div className="progress" style={{ height: '4px' }}>
                              <div
                                className="progress-bar progress-bar-striped"
                                style={{ width: `${(ua.progressValue / ua.targetValue) * 100}%` }}
                              />
                            </div>
                          </div>
                        )}
                      </div>
                      {ua.isEarned ? (
                        <span className="badge bg-success rounded-pill">Получено</span>
                      ) : (
                        <span className="badge bg-secondary rounded-pill">В процессе</span>
                      )}
                    </li>
                  ))}
                </ul>
              )}
            </div>
          </div>
        );
      })}
    </div>
  );
};

// Вспомогательная функция для перевода категорий на русский
function translateCategory(category) {
  const map = {
    'ДИСТАНЦИЯ': 'Дистанция',
    'ТРЕНИРОВКИ': 'Тренировки',
    'СИЛА': 'Сила',
    'ВЫНОСЛИВОСТЬ': 'Выносливость',
    'ДРУГОЕ': 'Прочее'
  };
  return map[category] || category;
}

export default Achievements;