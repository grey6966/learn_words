import { createRouter, createWebHistory } from 'vue-router'
import Home from '../views/Home.vue'
import WrongWords from '../views/WrongWords.vue'
import Statistics from '../views/Statistics.vue'

const routes = [
  {
    path: '/',
    name: 'Home',
    component: Home
  },
  {
    path: '/wrong',
    name: 'WrongWords',
    component: WrongWords
  },
  {
    path: '/stats',
    name: 'Statistics',
    component: Statistics
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router
