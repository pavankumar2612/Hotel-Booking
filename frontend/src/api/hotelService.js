import apiClient from './apiClient';

export const hotelService = {
  search: (params) => apiClient.get('/api/hotels/search', { params }),
  getById: (id) => apiClient.get(`/api/hotels/${id}`),
  getRooms: (hotelId) => apiClient.get(`/api/hotels/${hotelId}/rooms`),
  getAvailableRooms: (hotelId, checkIn, checkOut) =>
    apiClient.get(`/api/hotels/${hotelId}/rooms/available`, {
      params: { checkIn, checkOut },
    }),
};
