import axios from 'axios'

const request = axios.create({
  baseURL: 'http://localhost:8088/api',
  timeout: 10000
})

request.interceptors.request.use(config => {
  const token = localStorage.getItem('adminToken')
  if (token) {
    config.headers.Authorization = token
  }
  return config
})

request.interceptors.response.use(
  res => {
    if (res.data.code !== 200) {
      return Promise.reject(new Error(res.data.message || '请求失败'))
    }
    return res.data
  },
  err => {
    return Promise.reject(err)
  }
)

export function submitBooking(data) {
  return request.post('/banquet/book', data)
}

export function getBookingList(params) {
  return request.get('/banquet/list', { params })
}

export function updateBookingStatus(id, status) {
  return request.put(`/banquet/${id}/status`, { status })
}

export function deleteBooking(id) {
  return request.delete(`/banquet/${id}`)
}

export function adminLogin(data) {
  return request.post('/admin/login', data)
}

export default request
