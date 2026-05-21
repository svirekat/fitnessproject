import React, { createContext, useContext, useState, useCallback } from 'react';
import { getUserAchievements, getAchievementStats } from '../services/api';

const AchievementsContext = createContext();

export const useAchievements = () => {
  const context = useContext(AchievementsContext);
  if (!context) throw new Error('useAchievements must be used within AchievementsProvider');
  return context;
};

export const AchievementsProvider = ({ children }) => {
  const [summary, setSummary] = useState(null);
  const [stats, setStats] = useState(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);

  const refresh = useCallback(async (userId) => {
    if (!userId) return;
    setLoading(true);
    try {
      const [summaryRes, statsRes] = await Promise.all([
        getUserAchievements(userId),
        getAchievementStats(userId)
      ]);
      setSummary(summaryRes.data);
      setStats(statsRes.data);
      setError(null);
    } catch (err) {
      console.error(err);
      setError('Не удалось загрузить достижения');
    } finally {
      setLoading(false);
    }
  }, []);

  return (
    <AchievementsContext.Provider value={{ summary, stats, loading, error, refresh }}>
      {children}
    </AchievementsContext.Provider>
  );
};