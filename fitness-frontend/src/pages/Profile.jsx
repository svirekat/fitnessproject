import { useState, useEffect } from 'react';
import { useAuth } from '../contexts/AuthContext';
import { updateProfile, changePassword } from '../services/api';
import { FiEdit, FiKey, FiSave, FiX } from 'react-icons/fi';

const Profile = () => {
  const { user, updateUser } = useAuth();
  const [formData, setFormData] = useState({
    username: '',
    age: '',
    gender: '',
    height: '',
    weight: '',
    fitnessLevel: ''
  });
  const [isEditing, setIsEditing] = useState(false);
  const [loading, setLoading] = useState(false);
  const [message, setMessage] = useState({ text: '', type: '' });
  const [showPasswordForm, setShowPasswordForm] = useState(false);
  const [passwordData, setPasswordData] = useState({
    currentPassword: '',
    newPassword: '',
    confirmPassword: ''
  });

  // Заполняем форму при загрузке пользователя
  useEffect(() => {
    if (user) {
      setFormData({
        username: user.username || '',
        age: user.age || '',
        gender: user.gender || '',
        height: user.height || '',
        weight: user.weight || '',
        fitnessLevel: user.fitnessLevel || ''
      });
    }
  }, [user]);

  const handleChange = (e) => {
    const { name, value } = e.target;
    setFormData(prev => ({ ...prev, [name]: value }));
  };

  const handlePasswordChange = (e) => {
    const { name, value } = e.target;
    setPasswordData(prev => ({ ...prev, [name]: value }));
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setLoading(true);
    setMessage({ text: '', type: '' });
    try {
      // Преобразуем числовые поля
      const payload = {
        username: formData.username,
        age: formData.age ? parseInt(formData.age) : null,
        height: formData.height ? parseInt(formData.height) : null,
        weight: formData.weight ? parseFloat(formData.weight) : null,
        gender: formData.gender || null,
        fitnessLevel: formData.fitnessLevel || null
      };
      const response = await updateProfile(payload);
      if (response.data.success) {
        // Обновляем данные в контексте
        updateUser(response.data.profile);
        setMessage({ text: 'Профиль успешно обновлён!', type: 'success' });
        setIsEditing(false);
      } else {
        setMessage({ text: response.data.message || 'Ошибка обновления', type: 'danger' });
      }
    } catch (err) {
      console.error(err);
      setMessage({ text: 'Ошибка сервера', type: 'danger' });
    } finally {
      setLoading(false);
    }
  };

  const handlePasswordSubmit = async (e) => {
    e.preventDefault();
    if (passwordData.newPassword !== passwordData.confirmPassword) {
      setMessage({ text: 'Новый пароль и подтверждение не совпадают', type: 'danger' });
      return;
    }
    if (passwordData.newPassword.length < 6) {
      setMessage({ text: 'Новый пароль должен содержать минимум 6 символов', type: 'danger' });
      return;
    }
    setLoading(true);
    setMessage({ text: '', type: '' });
    try {
      const response = await changePassword({
        currentPassword: passwordData.currentPassword,
        newPassword: passwordData.newPassword
      });
      if (response.data.success) {
        setMessage({ text: 'Пароль успешно изменён!', type: 'success' });
        setPasswordData({ currentPassword: '', newPassword: '', confirmPassword: '' });
        setShowPasswordForm(false);
      } else {
        setMessage({ text: response.data.message || 'Ошибка смены пароля', type: 'danger' });
      }
    } catch (err) {
      setMessage({ text: 'Ошибка сервера', type: 'danger' });
    } finally {
      setLoading(false);
    }
  };

  if (!user) return <div className="container mt-4">Загрузка...</div>;

  return (
    <div className="container mt-4" style={{ maxWidth: '800px' }}>
      <div className="card shadow">
        <div className="card-header bg-primary text-white d-flex justify-content-between align-items-center">
          <h3 className="mb-0">Мой профиль</h3>
          {!isEditing && (
            <button className="btn btn-light btn-sm" onClick={() => setIsEditing(true)}>
            <FiEdit className="me-1" /> Редактировать
          </button>
          )}
        </div>
        <div className="card-body">
          {message.text && (
            <div className={`alert alert-${message.type} alert-dismissible fade show`} role="alert">
              {message.text}
              <button type="button" className="btn-close" onClick={() => setMessage({ text: '', type: '' })}></button>
            </div>
          )}

          {isEditing ? (
            // Форма редактирования
            <form onSubmit={handleSubmit}>
              <div className="mb-3">
                <label className="form-label">Имя пользователя</label>
                <input
                  type="text"
                  className="form-control"
                  name="username"
                  value={formData.username}
                  onChange={handleChange}
                  required
                />
              </div>
              <div className="mb-3">
                <label className="form-label">Email</label>
                <input type="email" className="form-control" value={user.email} disabled readOnly />
                <small className="text-muted">Email нельзя изменить</small>
              </div>
              <div className="row">
                <div className="col-md-6 mb-3">
                  <label className="form-label">Возраст (лет)</label>
                  <input
                    type="number"
                    className="form-control"
                    name="age"
                    value={formData.age}
                    onChange={handleChange}
                    min="14"
                    max="120"
                  />
                </div>
                <div className="col-md-6 mb-3">
                  <label className="form-label">Пол</label>
                  <select className="form-select" name="gender" value={formData.gender} onChange={handleChange}>
                    <option value="">Не указан</option>
                    <option value="Мужской">Мужской</option>
                    <option value="Женский">Женский</option>
                  </select>
                </div>
              </div>
              <div className="row">
                <div className="col-md-6 mb-3">
                  <label className="form-label">Рост (см)</label>
                  <input
                    type="number"
                    className="form-control"
                    name="height"
                    value={formData.height}
                    onChange={handleChange}
                    min="100"
                    max="250"
                  />
                </div>
                <div className="col-md-6 mb-3">
                  <label className="form-label">Вес (кг)</label>
                  <input
                    type="number"
                    step="0.1"
                    className="form-control"
                    name="weight"
                    value={formData.weight}
                    onChange={handleChange}
                    min="30"
                    max="300"
                  />
                </div>
              </div>
              <div className="mb-3">
                <label className="form-label">Уровень подготовки</label>
                <select className="form-select" name="fitnessLevel" value={formData.fitnessLevel} onChange={handleChange}>
                  <option value="">Не выбран</option>
                  <option value="Новичок">Новичок</option>
                  <option value="Средний">Средний</option>
                  <option value="Продвинутый">Продвинутый</option>
                </select>
              </div>
              <div className="d-flex gap-2">
                <button type="submit" className="btn btn-primary" disabled={loading}>
                  <FiSave className="me-1" /> {loading ? 'Сохранение...' : 'Сохранить'}
                </button>
                <button type="button" className="btn btn-secondary" onClick={() => {
                  setIsEditing(false);
                  // Сброс формы к исходным данным
                  setFormData({
                    username: user.username || '',
                    age: user.age || '',
                    gender: user.gender || '',
                    height: user.height || '',
                    weight: user.weight || '',
                    fitnessLevel: user.fitnessLevel || ''
                  });
                }}>
                  <FiX className="me-1" /> Отмена
                </button>
              </div>
            </form>
          ) : (
            // Режим просмотра
            <div>
              <div className="row mb-3">
                <div className="col-sm-4 fw-bold">Имя пользователя:</div>
                <div className="col-sm-8">{user.username}</div>
              </div>
              <div className="row mb-3">
                <div className="col-sm-4 fw-bold">Email:</div>
                <div className="col-sm-8">{user.email}</div>
              </div>
              <div className="row mb-3">
                <div className="col-sm-4 fw-bold">Возраст:</div>
                <div className="col-sm-8">{user.age || '—'} лет</div>
              </div>
              <div className="row mb-3">
                <div className="col-sm-4 fw-bold">Пол:</div>
                <div className="col-sm-8">{user.gender || '—'}</div>
              </div>
              <div className="row mb-3">
                <div className="col-sm-4 fw-bold">Рост:</div>
                <div className="col-sm-8">{user.height || '—'} см</div>
              </div>
              <div className="row mb-3">
                <div className="col-sm-4 fw-bold">Вес:</div>
                <div className="col-sm-8">{user.weight || '—'} кг</div>
              </div>
              <div className="row mb-3">
                <div className="col-sm-4 fw-bold">Уровень подготовки:</div>
                <div className="col-sm-8">{user.fitnessLevel || '—'}</div>
              </div>

              <hr />
              <div className="d-flex justify-content-between align-items-center">
                <button className="btn btn-outline-danger btn-sm" onClick={() => setShowPasswordForm(!showPasswordForm)}>
                <FiKey className="me-1" /> Сменить пароль
              </button>
              </div>

              {showPasswordForm && (
                <form onSubmit={handlePasswordSubmit} className="mt-3 p-3 border rounded">
                  <h6>Смена пароля</h6>
                  <div className="mb-2">
                    <label className="form-label">Текущий пароль</label>
                    <input
                      type="password"
                      className="form-control"
                      name="currentPassword"
                      value={passwordData.currentPassword}
                      onChange={handlePasswordChange}
                      required
                    />
                  </div>
                  <div className="mb-2">
                    <label className="form-label">Новый пароль</label>
                    <input
                      type="password"
                      className="form-control"
                      name="newPassword"
                      value={passwordData.newPassword}
                      onChange={handlePasswordChange}
                      required
                    />
                  </div>
                  <div className="mb-2">
                    <label className="form-label">Подтвердите новый пароль</label>
                    <input
                      type="password"
                      className="form-control"
                      name="confirmPassword"
                      value={passwordData.confirmPassword}
                      onChange={handlePasswordChange}
                      required
                    />
                  </div>
                  <div className="d-flex gap-2">
                    <button type="submit" className="btn btn-primary btn-sm" disabled={loading}>
                      Сохранить пароль
                    </button>
                    <button type="button" className="btn btn-secondary btn-sm" onClick={() => setShowPasswordForm(false)}>
                      Отмена
                    </button>
                  </div>
                </form>
              )}
            </div>
          )}
        </div>
      </div>
    </div>
  );
};

export default Profile;