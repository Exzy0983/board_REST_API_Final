import { createRouter, createWebHistory } from "vue-router";

import Home from '@/views/Home.vue'
import CreatePost from "@/views/CreatePost.vue";
import PostDetail from "@/views/PostDetail.vue";
import EditPost from "@/views/EditPost.vue";
import Login from '@/views/Login.vue'
import Signup from "@/views/Signup.vue";

const routes = [
  {
    path: '/',
    name: 'Home',
    component: Home
  },
  {
    path: '/posts/create',  
    name: 'CreatePost',
    component: CreatePost
  },
  {
    path: '/posts/:id',  
    name: 'PostDetail',
    component: PostDetail
  },
  {
    path: '/posts/:id/edit',  
    name: 'EditPost',
    component: EditPost
  },
  {
    path: '/signup',  
    name: 'Signup',
    component: Signup
  },
  {
    path: '/login',  
    name: 'Login',
    component: Login
  },
]

const router =  createRouter({
  history : createWebHistory(),
  routes
})

export default router