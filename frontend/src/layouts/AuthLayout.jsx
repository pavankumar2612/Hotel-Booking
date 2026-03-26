import React from 'react';
import { Outlet } from 'react-router-dom';

const AuthLayout = () => {
  return (
    <div className="auth-layout">
      <div className="auth-container">
        <div className="auth-header">
          <h1 className="auth-title">Hotel Booking</h1>
          <p className="auth-subtitle">Welcome to our premium service</p>
        </div>
        <div className="auth-content">
          {/* Outlet renders the child routes like /login or /register */}
          <Outlet />
        </div>
      </div>
    </div>
  );
};

export default AuthLayout;
