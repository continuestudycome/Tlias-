import { createRouter, createWebHistory, type RouteRecordRaw } from 'vue-router'
import { useAuthStore } from '../store/auth'

const routes: RouteRecordRaw[] = [
  { path: '/login', component: () => import('../views/LoginView.vue') },
  {
    path: '/',
    component: () => import('../views/LayoutView.vue'),
    redirect: '/depts',
    children: [
      { path: 'depts', component: () => import('../views/DeptsView.vue') },
      { path: 'emps', component: () => import('../views/EmpsView.vue') },
      { path: 'clazzs', component: () => import('../views/ClazzsView.vue') },
      { path: 'students', component: () => import('../views/StudentsView.vue') },
      { path: 'report', component: () => import('../views/ReportView.vue') },
      { path: 'logs', component: () => import('../views/LogsView.vue') },
    ],
  },
]

export const router = createRouter({
  history: createWebHistory(),
  routes,
})

router.beforeEach((to) => {
  const auth = useAuthStore()
  if (to.path === '/login') return true
  if (!auth.token) return { path: '/login', replace: true }
  return true
})

