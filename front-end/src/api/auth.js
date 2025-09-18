import request from './request'

// 用户登录
export const login = (data) => {
  return request({
    url: '/auth/login',
    method: 'post',
    data
  })
}

// 用户注册
export const register = (data) => {
  return request({
    url: '/auth/register',
    method: 'post',
    data
  })
}

// 刷新令牌
export const refreshToken = (refreshToken) => {
  return request({
    url: '/auth/refresh',
    method: 'post',
    data: refreshToken
  })
}

// 获取当前用户角色
export const getCurrentRole = () => {
  return request({
    url: '/user/role',
    method: 'get'
  })
}
