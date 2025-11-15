<script setup>
import {ref ,onMounted} from 'vue'
import {ElMessageBox,ElMessage} from 'element-plus'
import {useRouter} from 'vue-router'
import { 
  UserFilled, 
  HomeFilled, 
  DataAnalysis, 
  SwitchButton,
  School,
  User
} from '@element-plus/icons-vue'

//当前登录的学生
const user = ref('')
//获取路由实例
const router = useRouter()

//钩子函数
onMounted(()=>{
  //获取当前登录的学生
  const loginU = JSON.parse(localStorage.getItem('studentToken'))
  if(loginU && loginU.name){
    user.value = loginU.name
  }
})

//退出登录
const logout = () => {
  //弹出确认框
  ElMessageBox.confirm('您确认退出登录吗？','退出确认',
    {
      confirmButtonText: '确认退出',
      cancelButtonText: '取消', 
      type: 'warning',
      customClass: 'logout-confirm'
    }
  ).then(async() => {//点击确定执行的函数
      ElMessage.success('退出成功！')
      //清除本地存储的token
      localStorage.removeItem('studentToken')
      //跳转到学生登录页面
      router.push('/student/login')
    }).catch(() => {//点击取消执行的函数
      ElMessage.info('已取消退出')
    })
}

</script>

<template>
  <div class="common-layout">
    <el-container>
      <!-- Header 区域 -->
      <el-header class="header">
        <div class="header-left">
          <div class="logo">
            <el-icon :size="28"><School /></el-icon>
          </div>
          <span class="title">学生信息管理系统</span>
        </div>
        
        <div class="header-right">
          <!-- 用户信息 -->
          <div class="user-info">
            <el-avatar :size="36" class="user-avatar">
              <el-icon><User /></el-icon>
            </el-avatar>
            <span class="username">{{ user }}</span>
          </div>
          
          <!-- 退出按钮 -->
          <div class="action-buttons">
            <el-button 
              type="danger" 
              :icon="SwitchButton" 
              circle 
              class="action-btn"
              @click="logout"
              title="退出登录">
            </el-button>
          </div>
        </div>
      </el-header>
      
      <el-container>
        <!-- 左侧菜单 -->
        <el-aside width="220px" class="aside">
          <el-menu 
            router 
            :default-active="$route.path"
            class="sidebar-menu">
            <!-- 个人信息菜单 -->
            <el-menu-item index="/student/info">
              <el-icon><UserFilled /></el-icon>
              <span>个人信息</span>
            </el-menu-item>
            
            <!-- 班级信息菜单 -->
            <el-menu-item index="/student/class">
              <el-icon><HomeFilled /></el-icon>
              <span>班级信息</span>
            </el-menu-item>

            <!-- 成绩信息菜单 -->
            <el-menu-item index="/student/score">
              <el-icon><DataAnalysis /></el-icon>
              <span>成绩信息</span>
            </el-menu-item>
          </el-menu>
        </el-aside>
        
        <el-main class="main-content">
          <!-- 展示路由所跳转的组件-->
          <router-view></router-view>
        </el-main>
      </el-container>
      
    </el-container>
  </div>
</template>

<style scoped>
/* 整体布局 */
.common-layout {
  height: 100vh;
  overflow: hidden;
}

/* 顶部导航栏 - 使用绿色渐变主题（学生端） */
.header {
  background: linear-gradient(135deg, #43e97b 0%, #38f9d7 100%);
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 0 30px;
  height: 64px !important;
  position: relative;
  z-index: 100;
}

/* 左侧区域 */
.header-left {
  display: flex;
  align-items: center;
  gap: 16px;
}

.logo {
  width: 48px;
  height: 48px;
  background: rgba(255, 255, 255, 0.2);
  backdrop-filter: blur(10px);
  border-radius: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: white;
  transition: all 0.3s;
}

.logo:hover {
  background: rgba(255, 255, 255, 0.3);
  transform: scale(1.05);
}

.title {
  color: white;
  font-size: 22px;
  font-weight: bold;
  letter-spacing: 1px;
  text-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
}

/* 右侧区域 */
.header-right {
  display: flex;
  align-items: center;
  gap: 24px;
}

/* 用户信息 */
.user-info {
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 8px 16px;
  background: rgba(255, 255, 255, 0.15);
  backdrop-filter: blur(10px);
  border-radius: 24px;
  transition: all 0.3s;
}

.user-info:hover {
  background: rgba(255, 255, 255, 0.25);
}

.user-avatar {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  border: 2px solid white;
}

.username {
  color: white;
  font-size: 15px;
  font-weight: 500;
  min-width: 60px;
}

/* 操作按钮 */
.action-buttons {
  display: flex;
  gap: 12px;
}

.action-btn {
  width: 44px;
  height: 44px;
  padding: 0;
  transition: all 0.3s;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.15);
}

.action-btn:hover {
  transform: translateY(-2px) scale(1.05);
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.25);
}

/* 确保按钮是完美的圆形 */
:deep(.action-btn.el-button.is-circle) {
  padding: 0;
  width: 44px;
  height: 44px;
  border-radius: 50%;
}

:deep(.action-btn .el-icon) {
  font-size: 18px;
}

/* 侧边栏 */
.aside {
  background: white;
  border-right: 1px solid #e4e7ed;
  height: calc(100vh - 64px);
  overflow-y: auto;
}

.sidebar-menu {
  border-right: none;
  height: 100%;
}

/* 菜单项样式优化 */
:deep(.el-menu-item) {
  height: 50px;
  line-height: 50px;
  margin: 4px 8px;
  border-radius: 8px;
  transition: all 0.3s;
}

:deep(.el-menu-item:hover) {
  background: #f5f7fa;
}

:deep(.el-menu-item.is-active) {
  background: linear-gradient(135deg, #43e97b 0%, #38f9d7 100%);
  color: white;
}

:deep(.el-menu-item.is-active .el-icon) {
  color: white;
}

/* 主内容区域 */
.main-content {
  background: #f5f7fa;
  height: calc(100vh - 64px);
  overflow-y: auto;
}

/* 滚动条样式 */
.aside::-webkit-scrollbar,
.main-content::-webkit-scrollbar {
  width: 6px;
}

.aside::-webkit-scrollbar-thumb,
.main-content::-webkit-scrollbar-thumb {
  background: #dcdfe6;
  border-radius: 3px;
}

.aside::-webkit-scrollbar-thumb:hover,
.main-content::-webkit-scrollbar-thumb:hover {
  background: #c0c4cc;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .header {
    padding: 0 16px;
  }

  .title {
    font-size: 18px;
  }

  .username {
    display: none;
  }

  .action-buttons {
    gap: 8px;
  }
}
</style>