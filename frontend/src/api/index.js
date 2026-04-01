import axios from 'axios'

const api = axios.create({
  baseURL: 'http://localhost:8080/api',
  timeout: 10000
})

export const wordApi = {
  getAllWords: () => api.get('/words'),
  getAllWordsWithProgress: () => api.get('/words/with-progress'),
  getWordById: (id) => api.get(`/words/${id}`),
  getProgress: (id) => api.get(`/words/${id}/progress`),
  markAsKnow: (id) => api.post(`/words/${id}/know`),
  markAsDontKnow: (id) => api.post(`/words/${id}/dont-know`),
  getWrongWords: () => api.get('/words/wrong'),
  getStatistics: () => api.get('/words/statistics'),
  saveWord: (word) => api.post('/words', word),
  deleteWord: (id) => api.delete(`/words/${id}`)
}

export default api
