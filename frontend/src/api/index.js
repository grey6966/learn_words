import axios from 'axios'

const request = axios.create({
  baseURL: '/api',
  timeout: 10000
})

request.interceptors.response.use(
  response => response.data,
  error => {
    console.error('请求错误:', error)
    return Promise.reject(error)
  }
)

export const getStudyWords = (userId = 'default', limit = 10) => {
  return request.get('/words/study', { params: { userId, limit } })
}

export const getErrorWords = (userId = 'default', limit = 10) => {
  return request.get('/words/error', { params: { userId, limit } })
}

export const submitStudyResult = (data) => {
  return request.post('/words/study', data)
}

export const getProgress = (userId = 'default') => {
  return request.get('/words/progress', { params: { userId } })
}

export const getAllWords = () => {
  return request.get('/words/list')
}
