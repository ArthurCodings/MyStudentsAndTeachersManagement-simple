import axios from 'axios'
import router from '@/router'
import { ElMessage } from 'element-plus'

// 创建axios实例
const request = axios.create({
  baseURL: '/api',
  timeout: 60000
})

// 响应拦截器
request.interceptors.response.use(
    (response) => {//成功回调
      // 在收到请求之前做些什么
      return response.data
    },
    (error) => {//失败回调
      // 对接收错误做些什么
      if (error.response.status === 401) {
        // 登录过期
        ElMessage.error('登录过期，请重新登录')
        // 跳转学生登录页
        router.push('/student/login')
      }
      return Promise.reject(error)
    }
)

// 请求拦截器
request.interceptors.request.use(
    (config) => {
      const token = JSON.parse(localStorage.getItem('studentToken'))
      if (token && token.token) {
        config.headers.token = token.token
      }
      return config
    },  
    (error) => {
      // 对请求错误做些什么
      return Promise.reject(error)
    } 
)

export default request
