import { createRouter, createWebHistory } from 'vue-router'
import AdminLogin from '@/views/admin/AdminLogin.vue'
import AdminRegister from '@/views/admin/AdminRegister.vue'

import AdminIndex from '@/views/admin/AdminIndex.vue'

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
    // 父路由，使用 AdminIndex.vue 作为布局
    path: '/admin',
    name: 'AdminIndex',
    component: AdminIndex, // 这里的组件名要和 import 的一致
    // 访问 /admin 时，默认重定向到 /admin/dashboard
    redirect: '/admin/dashboard',
    meta: {
      title: '管理后台'
    },
    // 子路由会渲染在 
    children: [
      {
        // 系统首页
        path: 'dashboard', 
        name: 'Dashboard',
        component: () => import('@/views/admin/DashBoard.vue'),
        meta: { title: '系统首页' }
      },
      {
        // 会员管理列表页
        path: 'members/list',
        name: 'MemberList',
        component: () => import('@/views/admin/MemberManagement.vue'),
        meta: { title: '会员列表' }
      },
      // 种类列表
      {
        path: 'category/list',
        name: 'CategoryList',
        component: () => import('@/views/admin/AdminCategory.vue'),
        meta: { title: '种类列表 ' }
      },
      //订单列表
      {
        path: 'orders/list',
        name: 'OrderList',
        component: () => import('@/views/admin/AdminOrder.vue'),
        meta: { title: '订单列表' }
      },
      //商品列表
      {
        path: 'products/list',
        name: 'ProductList',
        component: () => import('@/views/admin/AdminProduct.vue'),
        meta: { title: '商品列表' }
      },
      {
        path: 'message/list',
        name: 'MessageList',
        component: () => import('@/views/admin/AdminMessage.vue'),
        meta: { title: '消息列表' }
      }
    ]
  }
]


const router = createRouter({
  history: createWebHistory(),
  routes
})
export default router