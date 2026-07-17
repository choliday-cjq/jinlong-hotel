import { createRouter, createWebHistory } from 'vue-router'
import Home from '../views/Home.vue'

const routes = [
  { path: '/', name: 'Home', component: Home, meta: { title: '锦龙酒店管理公司 - 首页' } },
  { path: '/hotels', name: 'Hotels', component: () => import('../views/Hotels.vue'), meta: { title: '酒店介绍' } },
  { path: '/food', name: 'Food', component: () => import('../views/Food.vue'), meta: { title: '美食鉴赏' } },
  { path: '/banquet', name: 'Banquet', component: () => import('../views/Banquet.vue'), meta: { title: '宴会预定' } },
  { path: '/contact', name: 'Contact', component: () => import('../views/Contact.vue'), meta: { title: '联系方式' } },
  { path: '/admin/login', name: 'AdminLogin', component: () => import('../views/AdminLogin.vue'), meta: { title: '后台登录' } },
  {
    path: '/admin',
    name: 'AdminDashboard',
    component: () => import('../views/AdminDashboard.vue'),
    meta: { title: '后台管理', requiresAuth: true }
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes,
  scrollBehavior() {
    return { top: 0 }
  }
})

router.beforeEach((to, from, next) => {
  document.title = to.meta.title || '锦龙酒店管理公司'
  if (to.meta.requiresAuth) {
    const token = localStorage.getItem('adminToken')
    if (!token) {
      return next('/admin/login')
    }
  }
  next()
})

export default router
