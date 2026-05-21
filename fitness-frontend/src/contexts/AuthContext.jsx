import React, { createContext, useState, useContext, useEffect } from 'react';
import { login as apiLogin, logout as apiLogout, checkAuth, getProfile, initializeAchievements } from '../services/api';

const AuthContext = createContext();

export const useAuth = () => useContext(AuthContext);

export const AuthProvider = ({ children }) => {
  const [user, setUser] = useState(null);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const checkSession = async () => {
      try {
        const response = await checkAuth();
        if (response.data.authenticated && response.data.user) {
          const profileRes = await getProfile();
          setUser(profileRes.data.profile);
        } else {
          setUser(null);
        }
      } catch (error) {
        console.error('Ошибка проверки сессии:', error);
        setUser(null);
      } finally {
        setLoading(false);
      }
    };
    checkSession();
  }, []);

  const login = async (email, password) => {
    const response = await apiLogin({ email, password });
    if (response.data.success) {
      const profileRes = await getProfile();
      const userData = profileRes.data.profile;
      if (userData && userData.id) {
        setUser(userData);
        try {
          await initializeAchievements(userData.id);
        } catch (err) {
          console.error('Ошибка инициализации достижений:', err);
        }
      } else {
        console.error('Не удалось получить профиль пользователя');
      }
    }
    return response.data;
  };

  const logout = async () => {
    await apiLogout();
    setUser(null);
  };

  const updateUser = (updatedUser) => {
    setUser(updatedUser);
  };

  const value = {
    user,
    loading,
    login,
    logout,
    updateUser,
  };

  return <AuthContext.Provider value={value}>{children}</AuthContext.Provider>;
};