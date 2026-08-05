import axios from 'axios';

const API_BASE_URL = import.meta.env.VITE_API_BASE_URL || '/api';

const api = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
});

// Request Interceptor: Attach JWT Token
api.interceptors.request.use(
  (config) => {
    const token = localStorage.getItem('jwt_token');
    if (token) {
      config.headers.Authorization = `Bearer ${token}`;
    }
    return config;
  },
  (error) => Promise.reject(error)
);

// Response Interceptor: Unauthorized Redirection
api.interceptors.response.use(
  (response) => response,
  (error) => {
    if (error.response && error.response.status === 401) {
      localStorage.removeItem('jwt_token');
      localStorage.removeItem('user_info');
      if (window.location.pathname !== '/login' && window.location.pathname !== '/register') {
        window.location.href = '/login';
      }
    }
    return Promise.reject(error);
  }
);

// API Service Wrappers
export const authService = {
  login: (data) => api.post('/auth/login', data),
  register: (data) => api.post('/auth/register', data),
  forgotPassword: (data) => api.post('/auth/forgot-password', data),
  resetPassword: (data) => api.post('/auth/reset-password', data),
  changePassword: (data) => api.post('/auth/change-password', data),
};

export const userService = {
  getProfile: () => api.get('/user/profile'),
  updateProfile: (data) => api.put('/user/profile', data),
  getStreak: () => api.get('/aptitude/streak'),
};

export const resumeService = {
  uploadResume: (formData) => api.post('/resumes/upload', formData, {
    headers: { 'Content-Type': 'multipart/form-data' },
  }),
  getResumes: () => api.get('/resumes'),
  deleteResume: (id) => api.delete(`/resumes/${id}`),
};

export const aiService = {
  generateQuestions: (data) => api.post('/ai/questions/generate', data),
  getSavedQuestions: () => api.get('/ai/questions/saved'),
  toggleSaveQuestion: (id) => api.post(`/ai/questions/${id}/toggle-save`),
};

export const interviewService = {
  startInterview: (data) => api.post('/interviews/start', data),
  submitAnswer: (data) => api.post('/interviews/submit-answer', data),
  finishInterview: (id) => api.post(`/interviews/${id}/finish`),
  getInterviews: () => api.get('/interviews'),
  getInterviewDetails: (id) => api.get(`/interviews/${id}`),
  getQuestions: (id) => api.get(`/interviews/${id}/questions`),
  getAnswers: (id) => api.get(`/interviews/${id}/answers`),
};

export const codingService = {
  getQuestions: (params) => api.get('/coding/questions', { params }),
  getQuestionBySlug: (slug) => api.get(`/coding/questions/${slug}`),
  submitCode: (data) => api.post('/coding/submit', data),
  getSubmissions: () => api.get('/coding/submissions'),
};

export const aptitudeService = {
  getQuestions: (params) => api.get('/aptitude/questions', { params }),
  submitAnswer: (data) => api.post('/aptitude/submit', data),
  getStats: () => api.get('/aptitude/stats'),
};

export const analyticsService = {
  getAnalytics: () => api.get('/analytics/dashboard'),
  getDashboardStats: () => api.get('/analytics/dashboard'),
  generateReport: (type) => api.post('/analytics/reports/generate', null, { params: { type } }),
  getReports: () => api.get('/analytics/reports'),
};

export const notificationService = {
  getNotifications: () => api.get('/notifications'),
  markAsRead: (id) => api.post(`/notifications/${id}/read`),
  markAllAsRead: () => api.post('/notifications/read-all'),
};

export const adminService = {
  getUsers: () => api.get('/admin/users'),
  toggleBlockUser: (id) => api.post(`/admin/users/${id}/toggle-block`),
  deleteUser: (id) => api.delete(`/admin/users/${id}`),
  getMetrics: () => api.get('/admin/metrics'),
};

export default api;
