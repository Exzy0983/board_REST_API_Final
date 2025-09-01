import api from './index'

export const authAPI = {
  signup : async (UserData) => {
    const response = await api.post('/auth/signup', UserData)
    return response.data
  },

  login : async (credentials) => {
    const response = await api.post('/auth/login', credentials)
    return response.data
  }
}

export const tokenManager = {
  setToken : (token) => {
    localStorage.setItem('authToken', token)
    api.defaults.headers.common['Authorization'] = `Bearer ${token}`
  },

  getToken : () => {
    return localStorage.getItem('authToken')
  },

  removeToken : () => {
    localStorage.removeItem('authToken')
    delete api.defaults.headers.common['Authorization']
  },

  hasToken : () => {
    return !!localStorage.getItem('authToken') 
  },

  initToken : () => {
    const token = localStorage.getItem('authToken')
    if(token){
      api.defaults.headers.common['Authorization'] = `Bearer ${token}`
    }
  }
}