import apiClient from './apiClient';

export const promotionService = {
  validate: (code, amount) =>
    apiClient.get('/api/promotions/validate', { params: { code, amount } }),
  getActive: () => apiClient.get('/api/promotions'),
};
