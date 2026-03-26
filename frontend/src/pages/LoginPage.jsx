import React, { useState, useEffect } from 'react';
import { Link, useNavigate, useLocation } from 'react-router-dom';
import InputField from '../components/InputField';
import Button from '../components/Button';
import ErrorMessage from '../components/ErrorMessage';
import { authService } from '../api/authService';
import { useAuth } from '../context/AuthContext';

const LoginPage = () => {
  const [formData, setFormData] = useState({ email: '', password: '' });
  const [errors, setErrors] = useState({});
  const [apiError, setApiError] = useState('');
  const [loading, setLoading] = useState(false);
  
  const navigate = useNavigate();
  const location = useLocation();
  const { login, isAuthenticated, loading: authLoading } = useAuth();

  useEffect(() => {
    if (!authLoading && isAuthenticated) {
      const fromPath = location?.state?.from?.pathname || '/search';
      const fromState = location?.state?.from?.state || {};
      navigate(fromPath, { replace: true, state: fromState });
    }
  }, [isAuthenticated, authLoading, navigate, location]);

  const validateForm = () => {
    const newErrors = {};
    if (!formData.email) newErrors.email = 'Email is required';
    else if (!/\S+@\S+\.\S+/.test(formData.email)) newErrors.email = 'Email format is invalid';
    
    if (!formData.password) newErrors.password = 'Password is required';
    
    setErrors(newErrors);
    return Object.keys(newErrors).length === 0;
  };

  const handleChange = (e) => {
    const { name, value } = e.target;
    setFormData(prev => ({ ...prev, [name]: value }));
    // Clear error when user types
    if (errors[name]) {
      setErrors(prev => ({ ...prev, [name]: undefined }));
    }
    setApiError('');
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    if (!validateForm()) return;

    setLoading(true);
    setApiError('');

    try {
      const response = await authService.login(formData);
      // Expected response contains token and user body
      login(response.user, response.token);
      
      const fromPath = location?.state?.from?.pathname || '/search';
      const fromState = location?.state?.from?.state || {};
      navigate(fromPath, { replace: true, state: fromState });
    } catch (error) {
      setApiError(error);
    } finally {
      setLoading(false);
    }
  };

  // Show loading while redirecting authenticated user to dashboard
  if (!authLoading && isAuthenticated) {
    return (
      <div className="min-h-screen flex items-center justify-center bg-slate-50">
        <div className="animate-spin rounded-full h-12 w-12 border-b-2 border-emerald-600" />
      </div>
    );
  }

  return (
    <div className="min-h-screen bg-slate-50 flex flex-col justify-center items-center p-4 font-sans selection:bg-emerald-200">
      <div className="w-full max-w-md bg-white p-8 sm:p-10 rounded-3xl shadow-xl shadow-slate-200/50 border border-slate-100">
        <div className="text-center mb-8">
          <h2 className="text-3xl font-extrabold text-slate-900 mb-2">Welcome Back</h2>
          <p className="text-slate-500 font-medium">Log in to your account</p>
        </div>
        
        <ErrorMessage message={apiError} />
        
        <form onSubmit={handleSubmit} className="flex flex-col gap-5">
          <InputField
            label="Email Address"
            id="email"
            type="email"
            value={formData.email}
            onChange={handleChange}
            placeholder="Enter your email"
            error={errors.email}
            required
          />
          <InputField
            label="Password"
            id="password"
            type="password"
            value={formData.password}
            onChange={handleChange}
            placeholder="Enter your password"
            error={errors.password}
            required
          />
          
          <div className="mt-2">
            <Button type="submit" fullWidth loading={loading}>
              Sign In
            </Button>
          </div>
        </form>
        
        <div className="mt-8 text-center text-sm text-slate-500 font-medium">
          <p>Don't have an account? <Link to="/register" className="text-emerald-600 hover:text-emerald-700 hover:underline ml-1">Sign up</Link></p>
        </div>
      </div>
    </div>
  );
};

export default LoginPage;
