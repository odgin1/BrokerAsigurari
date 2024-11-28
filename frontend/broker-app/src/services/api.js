import axios from 'axios';

const api = axios.create({
  baseURL: 'http://localhost:12000/api/v1',
});

export default api;
