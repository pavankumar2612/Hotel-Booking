import apiClient from './apiClient';

export const bookingService = {
  create: (data) => apiClient.post('/api/bookings', data),
  getMyBookings: () => apiClient.get('/api/bookings'),
  getById: (id) => apiClient.get(`/api/bookings/${id}`),
  cancel: (id) => apiClient.patch(`/api/bookings/${id}/cancel`),
};
