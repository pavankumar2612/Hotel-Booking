import apiClient from './apiClient';

export const authService = {
  register: async (userData) => {
    const response = await apiClient.post('/api/auth/register', userData);
    return response.data;
  },
  login: async (credentials) => {
    const response = await apiClient.post('/api/auth/login', credentials);
    return response.data;
  },
  me: async () => {
    const response = await apiClient.get('/api/auth/me');
    return response.data;
  },
};
