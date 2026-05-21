import React from 'react'
import ReactDOM from 'react-dom/client'
import { AuthProvider } from './contexts/AuthContext';
import { AchievementsProvider } from './contexts/AchievementsContext';
import App from './App.jsx'
import 'bootstrap/dist/css/bootstrap.min.css'
import './index.css'

ReactDOM.createRoot(document.getElementById('root')).render(
  <AuthProvider>
    <AchievementsProvider>
      <App />
    </AchievementsProvider>
  </AuthProvider>
)