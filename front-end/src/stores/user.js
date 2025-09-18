import { defineStore } from 'pinia'
import { ref, computed } from 'vue'
import { login, getCurrentRole } from '@/api/auth'
import Cookies from 'js-cookie'

export const useUserStore = defineStore('user', () => {
  const user = ref(null)
  const token = ref(Cookies.get('token') || '')
  const refreshToken = ref(Cookies.get('refreshToken') || '')

  const isLoggedIn = computed(() => !!token.value)
  const isAdmin = computed(() => user.value?.roleKey === 'ADMIN')

  // 初始化用户信息
  const initUser = async () => {
    if (token.value) {
      try {
        const response = await getCurrentRole()
        if (response.code === 1) {
          user.value = { roleKey: response.data.roleKey }
        }
      } catch (error) {
        console.error('获取用户信息失败:', error)
        logout()
      }
    }
  }

  // 登录
  const loginUser = async (loginData) => {
    try {
      const response = await login(loginData)
      if (response.code === 1) {
        user.value = response.data.user
        token.value = response.data.token
        refreshToken.value = response.data.refreshToken
        
        // 保存到Cookie
        Cookies.set('token', token.value, { expires: 1 })
        Cookies.set('refreshToken', refreshToken.value, { expires: 7 })
        
        return { success: true, message: response.msg }
      } else {
        return { success: false, message: response.msg }
      }
    } catch (error) {
      return { success: false, message: '登录失败，请重试' }
    }
  }

  // 登出
  const logout = () => {
    user.value = null
    token.value = ''
    refreshToken.value = ''
    Cookies.remove('token')
    Cookies.remove('refreshToken')
  }

  // 更新用户信息
  const updateUser = (userData) => {
    user.value = { ...user.value, ...userData }
  }

  return {
    user,
    token,
    refreshToken,
    isLoggedIn,
    isAdmin,
    initUser,
    loginUser,
    logout,
    updateUser
  }
})
