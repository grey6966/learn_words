import { createRouter, createWebHistory } from 'vue-router'
import Study from '../views/Study.vue'
import ErrorBook from '../views/ErrorBook.vue'
import Progress from '../views/Progress.vue'

const routes = [
  {
    path: '/',
    redirect: '/study'
  },
  {
    path: '/study',
    name: 'Study',
    component: Study
  },
  {
    path: '/error',
    name: 'ErrorBook',
    component: ErrorBook
  },
  {
    path: '/progress',
    name: 'Progress',
    component: Progress
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router
