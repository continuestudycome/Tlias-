import axios from 'axios'
import { useAuthStore } from '../store/auth'
import { router } from '../router'

export const http = axios.create({
  baseURL: '/api',
  timeout: 15000,
})

http.interceptors.request.use((config) => {
  const auth = useAuthStore()
  if (auth.token) {
    config.headers = config.headers || {}
    config.headers['token'] = auth.token
  }
  return config
})

http.interceptors.response.use(
  (res) => res,
  (err) => {
    if (err?.response?.status === 401) {
      const auth = useAuthStore()
      auth.logout()
      router.replace('/login')
    }
    return Promise.reject(err)
  },
)

