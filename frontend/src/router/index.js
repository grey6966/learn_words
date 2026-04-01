import { createRouter, createWebHistory } from 'vue-router'
import Home from '../views/Home.vue'
import Study from '../views/Study.vue'
import WrongWords from '../views/WrongWords.vue'

const routes = [
  {
    path: '/',
    name: 'Home',
    component: Home
  },
  {
    path: '/study',
    name: 'Study',
    component: Study
  },
  {
    path: '/wrong-words',
    name: 'WrongWords',
    component: WrongWords
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router
