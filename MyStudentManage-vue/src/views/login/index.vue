<script setup>
import { ref } from 'vue'
import { loginApi } from '@/api/login'
import { studentLoginApi } from '@/studentLog/api/student'
import { ElMessage } from 'element-plus'
import { useRouter } from 'vue-router'
import { User, Lock, School } from '@element-plus/icons-vue'

//数据模型
let loginForm = ref({username:'', password:''})
let studentForm = ref({name:'', studentId:''})
let loginType = ref('teacher') // 默认为教师登录
let loading = ref(false)
const router = useRouter()

//教师登录
const teacherLogin = async () => {
  if (!loginForm.value.username) {
    ElMessage.warning('请输入用户名！')
    return
  }
  if (!loginForm.value.password) {
    ElMessage.warning('请输入密码！')
    return
  }
  
  loading.value = true
  try {
    const result = await loginApi(loginForm.value)
    if (result.code == 1) {
      ElMessage.success('登录成功！')
      localStorage.setItem('token', JSON.stringify(result.data))
      router.push('/')
    } else {
      ElMessage.error(result.msg)
    }
  } finally {
    loading.value = false
  }
}

//学生登录
const studentLogin = async () => {
  if (!studentForm.value.name) {
    ElMessage.warning('请输入姓名！')
    return
  }
  if (!studentForm.value.studentId) {
    ElMessage.warning('请输入学号！')
    return
  }
  
  loading.value = true
  try {
    const result = await studentLoginApi(studentForm.value)
    if (result.code == 1) {
      ElMessage.success('登录成功！')
      localStorage.setItem('studentToken', JSON.stringify(result.data))
      router.push('/student')
    } else {
      ElMessage.error(result.msg)
    }
  } finally {
    loading.value = false
  }
}

//统一登录处理
const handleLogin = () => {
  if (loginType.value === 'teacher') {
    teacherLogin()
  } else {
    studentLogin()
  }
}

//重置
const clear = () => {
  loginForm.value.username = ''
  loginForm.value.password = ''
  studentForm.value.name = ''
  studentForm.value.studentId = ''
}

// 按Enter键登录
const handleKeyup = (e) => {
  if (e.key === 'Enter') {
    handleLogin()
  }
}
</script>

<template>
  <div class="login-container">
    <!-- 背景装饰 -->
    <div class="bg-decoration">
      <div class="circle circle-1"></div>
      <div class="circle circle-2"></div>
      <div class="circle circle-3"></div>
    </div>

    <!-- 登录卡片 -->
    <div class="login-card">
      <!-- 系统Logo和标题 -->
      <div class="login-header">
        <div class="logo">
          <el-icon :size="50" color="#409EFF"><School /></el-icon>
        </div>
        <h1 class="system-title">学生信息管理系统</h1>
        <p class="system-subtitle">Student Information Management System</p>
      </div>

      <!-- 登录类型切换 -->
      <div class="login-type-tabs">
        <div 
          class="tab-item" 
          :class="{ active: loginType === 'teacher' }"
          @click="loginType = 'teacher'; clear()">
          <el-icon><User /></el-icon>
          <span>教师登录</span>
        </div>
        <div 
          class="tab-item" 
          :class="{ active: loginType === 'student' }"
          @click="loginType = 'student'; clear()">
          <el-icon><School /></el-icon>
          <span>学生登录</span>
        </div>
      </div>

      <!-- 登录表单 -->
      <div class="login-form">
        <!-- 教师登录表单 -->
        <transition name="fade">
          <el-form 
            v-if="loginType === 'teacher'" 
            :model="loginForm"
            @keyup.enter="handleLogin">
            <el-form-item>
              <el-input 
                v-model="loginForm.username" 
                placeholder="请输入用户名"
                size="large"
                clearable>
                <template #prefix>
                  <el-icon><User /></el-icon>
                </template>
              </el-input>
            </el-form-item>

            <el-form-item>
              <el-input 
                v-model="loginForm.password" 
                type="password"
                placeholder="请输入密码"
                size="large"
                show-password
                clearable>
                <template #prefix>
                  <el-icon><Lock /></el-icon>
                </template>
              </el-input>
            </el-form-item>
          </el-form>
        </transition>

        <!-- 学生登录表单 -->
        <transition name="fade">
          <el-form 
            v-if="loginType === 'student'" 
            :model="studentForm"
            @keyup.enter="handleLogin">
            <el-form-item>
              <el-input 
                v-model="studentForm.name" 
                placeholder="请输入姓名"
                size="large"
                clearable>
                <template #prefix>
                  <el-icon><User /></el-icon>
                </template>
              </el-input>
            </el-form-item>

            <el-form-item>
              <el-input 
                v-model="studentForm.studentId" 
                placeholder="请输入学号"
                size="large"
                clearable>
                <template #prefix>
                  <el-icon><School /></el-icon>
                </template>
              </el-input>
            </el-form-item>
          </el-form>
        </transition>

        <!-- 操作按钮 -->
        <div class="login-actions">
          <el-button 
            type="primary" 
            size="large"
            class="login-btn"
            :loading="loading"
            @click="handleLogin">
            {{ loading ? '登录中...' : '登 录' }}
          </el-button>
          <el-button 
            size="large"
            class="reset-btn"
            @click="clear">
            重 置
          </el-button>
        </div>
      </div>

      <!-- 底部信息 -->
      <div class="login-footer">
        <p>© 2025 学生信息管理系统 All Rights Reserved</p>
      </div>
    </div>
  </div>
</template>

<style scoped>
/* 登录容器 */
.login-container {
  position: relative;
  width: 100%;
  min-height: 100vh;
  display: flex;
  justify-content: center;
  align-items: center;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  overflow: hidden;
}

/* 背景装饰 */
.bg-decoration {
  position: absolute;
  width: 100%;
  height: 100%;
  overflow: hidden;
}

.circle {
  position: absolute;
  border-radius: 50%;
  background: rgba(255, 255, 255, 0.1);
  animation: float 20s infinite;
}

.circle-1 {
  width: 300px;
  height: 300px;
  top: -100px;
  left: -100px;
  animation-delay: 0s;
}

.circle-2 {
  width: 200px;
  height: 200px;
  bottom: -50px;
  right: -50px;
  animation-delay: 5s;
}

.circle-3 {
  width: 150px;
  height: 150px;
  top: 50%;
  right: 10%;
  animation-delay: 10s;
}

@keyframes float {
  0%, 100% {
    transform: translateY(0) rotate(0deg);
  }
  50% {
    transform: translateY(-20px) rotate(180deg);
  }
}

/* 登录卡片 */
.login-card {
  position: relative;
  width: 450px;
  padding: 40px;
  background: rgba(255, 255, 255, 0.95);
  backdrop-filter: blur(10px);
  border-radius: 20px;
  box-shadow: 0 20px 60px rgba(0, 0, 0, 0.3);
  animation: slideIn 0.5s ease-out;
}

@keyframes slideIn {
  from {
    opacity: 0;
    transform: translateY(-50px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
  }
}

/* 登录头部 */
.login-header {
  text-align: center;
  margin-bottom: 30px;
}

.logo {
  margin-bottom: 20px;
  animation: pulse 2s infinite;
}

@keyframes pulse {
  0%, 100% {
    transform: scale(1);
  }
  50% {
    transform: scale(1.05);
  }
}

.system-title {
  font-size: 28px;
  font-weight: bold;
  color: #303133;
  margin: 0 0 10px 0;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
  background-clip: text;
}

.system-subtitle {
  font-size: 14px;
  color: #909399;
  margin: 0;
  letter-spacing: 1px;
}

/* 登录类型切换 */
.login-type-tabs {
  display: flex;
  gap: 10px;
  margin-bottom: 30px;
  background: #f5f7fa;
  padding: 5px;
  border-radius: 12px;
}

.tab-item {
  flex: 1;
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 8px;
  padding: 12px;
  border-radius: 8px;
  cursor: pointer;
  transition: all 0.3s;
  color: #606266;
  font-size: 15px;
  font-weight: 500;
}

.tab-item:hover {
  background: rgba(64, 158, 255, 0.1);
  color: #409EFF;
}

.tab-item.active {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
  box-shadow: 0 4px 12px rgba(102, 126, 234, 0.4);
}

/* 登录表单 */
.login-form {
  margin-bottom: 20px;
}

/* 表单过渡动画 */
.fade-enter-active, .fade-leave-active {
  transition: all 0.3s ease;
}

.fade-enter-from {
  opacity: 0;
  transform: translateX(20px);
}

.fade-leave-to {
  opacity: 0;
  transform: translateX(-20px);
}

/* 表单项间距 */
:deep(.el-form-item) {
  margin-bottom: 24px;
}

/* 输入框样式 */
:deep(.el-input__wrapper) {
  border-radius: 10px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.05);
  transition: all 0.3s;
}

:deep(.el-input__wrapper:hover) {
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
}

:deep(.el-input__wrapper.is-focus) {
  box-shadow: 0 4px 12px rgba(102, 126, 234, 0.3);
}

/* 操作按钮 */
.login-actions {
  display: flex;
  gap: 12px;
  margin-top: 30px;
}

.login-btn {
  flex: 2;
  height: 48px;
  font-size: 16px;
  font-weight: 600;
  border-radius: 10px;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  border: none;
  transition: all 0.3s;
}

.login-btn:hover {
  transform: translateY(-2px);
  box-shadow: 0 8px 20px rgba(102, 126, 234, 0.4);
}

.login-btn:active {
  transform: translateY(0);
}

.reset-btn {
  flex: 1;
  height: 48px;
  font-size: 16px;
  border-radius: 10px;
  transition: all 0.3s;
}

.reset-btn:hover {
  transform: translateY(-2px);
}

/* 底部信息 */
.login-footer {
  text-align: center;
  margin-top: 30px;
  padding-top: 20px;
  border-top: 1px solid #e4e7ed;
}

.login-footer p {
  margin: 0;
  font-size: 13px;
  color: #909399;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .login-card {
    width: 90%;
    padding: 30px 20px;
  }

  .system-title {
    font-size: 24px;
  }

  .circle {
    display: none;
  }
}
</style>