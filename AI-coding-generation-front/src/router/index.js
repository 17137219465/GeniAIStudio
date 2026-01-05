import {createRouter,createWebHashHistory } from 'vue-router'
import Test from '@/views/test/test.vue'

const routes = [
  { path: '/test', component: Test }
]

const router = createRouter({
  history: createWebHashHistory(),
  routes,
})

export default router