import React from 'react';
import { useAuth } from '../context/AuthContext';
import { useNavigate } from 'react-router-dom';
import Button from '../components/Button';

const Dashboard = () => {
  const { user, logout } = useAuth();
  const navigate = useNavigate();

  const handleLogout = () => {
    logout();
    navigate('/login');
  };

  return (
    <div className="dashboard-container">
      <div className="dashboard-header">
        <h1>Dashboard</h1>
        <Button onClick={handleLogout} variant="secondary">Logout</Button>
      </div>
      <div className="dashboard-content">
        <h2>Welcome back, {user?.name || 'User'}!</h2>
        <p>This is a protected route. Only authenticated users can see this page.</p>
        <div className="user-details">
          <h3>Your details:</h3>
          <p><strong>Name:</strong> {user?.name}</p>
          <p><strong>Email:</strong> {user?.email}</p>
        </div>
        <div className="mt-6 flex gap-4">
          <button
            onClick={() => navigate('/create-skill')}
            className="px-6 py-3 bg-emerald-600 text-white rounded-xl font-medium hover:bg-emerald-700"
          >
            Search
          </button>
          <button
            onClick={() => navigate('/profile')}
            className="px-6 py-3 border border-slate-300 text-slate-700 rounded-xl font-medium hover:bg-slate-50"
          >
            My Bookings
          </button>
        </div>
      </div>
    </div>
  );
};

export default Dashboard;
