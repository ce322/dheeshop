import { createRouter, createWebHistory } from 'vue-router'
import AdminLogin from '@/views/AdminLogin.vue'
import AdminRegister from '@/views/AdminRegister.vue'


const routes = [
  {
    path: '/',
    redirect: '/admin/login'
  },
  {
    path: '/admin/login',
    name: 'AdminLogin',
    component: AdminLogin,
    meta: {
      title: '管理员登录'
    }
  },
  {
    path: '/admin/register',
    name: 'AdminRegister',
    component: AdminRegister,
    meta: {
      title: '管理员注册'
    }
  },
  {
    path: '/admin/index',
    name: 'AdminIndex',
    component: ()=>import('@/views/AdminIndex.vue'),
    meta: {
      title: '管理员首页'
    }
  }
]

// 创建router实例
const router = createRouter({
  history: createWebHistory(),
  routes
})
export default router
