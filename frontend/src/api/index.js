import axios from 'axios'

const request = axios.create({
  baseURL: '/api',
  timeout: 10000
})

export const getRandomWords = (limit = 10) => {
  return request.get(`/words/random?limit=${limit}`)
}

export const getUnlearnedWords = (limit = 10) => {
  return request.get(`/words/unlearned?limit=${limit}`)
}

export const recordLearning = (wordId, isKnown) => {
  return request.post('/learning/record', { wordId, isKnown })
}

export const getStatistics = () => {
  return request.get('/learning/statistics')
}

export const getWrongWords = () => {
  return request.get('/wrong-words/detail')
}

export const removeWrongWord = (wordId) => {
  return request.delete(`/wrong-words/${wordId}`)
}

export default request
