import axios from 'axios';

const api = axios.create({
  baseURL: '/api',
  withCredentials: true,
  headers: {
    'Content-Type': 'application/json',
  },
});

// --- Auth ---
export const register = (userData) => api.post('/auth/register', userData);
export const login = (credentials) => api.post('/auth/login', credentials);
export const logout = () => api.post('/auth/logout');
export const checkAuth = () => api.get('/auth/check');
export const changePassword = (data) => api.post('/auth/change-password', data);

// --- User profile ---
export const getProfile = () => api.get('/user/profile');
export const updateProfile = (profileData) => api.put('/user/profile', profileData);

// --- Workouts ---
export const getWorkouts = (userId) => api.get(`/users/${userId}/workouts`);
export const getUpcomingWorkouts = (userId) => api.get(`/users/${userId}/workouts/upcoming`);
export const getCompletedWorkouts = (userId) => api.get(`/users/${userId}/workouts/completed`);
export const getWorkoutById = (userId, workoutId) => api.get(`/users/${userId}/workouts/${workoutId}`);
export const createWorkout = (userId, workoutData) => api.post(`/users/${userId}/workouts`, workoutData);
export const updateWorkout = (userId, workoutId, workoutData) => api.put(`/users/${userId}/workouts/${workoutId}`, workoutData);
export const deleteWorkout = (userId, workoutId) => api.delete(`/users/${userId}/workouts/${workoutId}`);
export const completeWorkout = (userId, workoutId) => api.patch(`/users/${userId}/workouts/${workoutId}/complete`);

// --- Exercises ---
export const getAllExercises = () => api.get('/exercises/');
export const getExercisesByMuscle = (muscleGroup) => api.get(`/exercises/muscle/${muscleGroup}`);
export const getExercisesByType = (type) => api.get(`/exercises/type/${type}`);
export const getMuscleGroups = () => api.get('/exercises/muscle-groups');

// --- Achievements ---
export const initializeAchievements = (userId) => api.post(`/users/${userId}/achievements/initialize`);
export const getUserAchievements = (userId) => api.get(`/users/${userId}/achievements`);
export const getEarnedAchievements = (userId) => api.get(`/users/${userId}/achievements/earned`);
export const getAchievementStats = (userId) => api.get(`/users/${userId}/achievements/stats`);

export default api;