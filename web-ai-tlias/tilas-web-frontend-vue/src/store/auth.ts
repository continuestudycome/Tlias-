import { defineStore } from 'pinia'

type User = { id: number; username: string; name: string } | null

export const useAuthStore = defineStore('auth', {
  state: () => ({
    token: localStorage.getItem('token') || '',
    user: (localStorage.getItem('user')
      ? JSON.parse(localStorage.getItem('user') as string)
      : null) as User,
  }),
  actions: {
    setLogin(token: string, user: User) {
      this.token = token
      this.user = user
      localStorage.setItem('token', token)
      localStorage.setItem('user', JSON.stringify(user))
    },
    logout() {
      this.token = ''
      this.user = null
      localStorage.removeItem('token')
      localStorage.removeItem('user')
    },
  },
})

