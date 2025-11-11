<script setup>
import {ref ,onMounted} from 'vue'
import {ElMessageBox,ElMessage} from 'element-plus'
import {useRouter} from 'vue-router'
import {
  Promotion,
  Menu,
  HomeFilled,
  UserFilled,
  Tools,
  HelpFilled,
  Avatar,
  Histogram,
  InfoFilled,
  Share,
  DataAnalysis,
  EditPen,
  SwitchButton,
  School,
  User
} from '@element-plus/icons-vue'

//当前登录的员工
const user = ref('')
//获取路由实例
const router = useRouter()

//钩子函数
onMounted(()=>{
  //获取当前登录的员工
  const loginU = JSON.parse(localStorage.getItem('token'))
  if(loginU && loginU.name){
    user.value = loginU.name
  }
})

//修改密码
const changePassword = () => {
  ElMessage.info('修改密码功能开发中...')
}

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
      localStorage.removeItem('token')
      //跳转到登录页面
      router.push('/login')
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
          
          <!-- 操作按钮 -->
          <div class="action-buttons">
            <el-button 
              type="info" 
              :icon="EditPen" 
              circle 
              class="action-btn"
              @click="changePassword"
              title="修改密码">
            </el-button>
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
            <!-- 首页菜单 -->
            <el-menu-item index="/index">
              <el-icon><Promotion /></el-icon>
              <span>首页</span>
            </el-menu-item>
            
            <!-- 班级管理菜单 -->
            <el-sub-menu index="/manage">
              <template #title>
                <el-icon><Menu /></el-icon>
                <span>班级学生管理</span>
              </template>
              <el-menu-item index="/class">
                <el-icon><HomeFilled /></el-icon>
                <span>班级管理</span>
              </el-menu-item>
              <el-menu-item index="/stu">
                <el-icon><UserFilled /></el-icon>
                <span>学生管理</span>
              </el-menu-item>
            </el-sub-menu>
            
            <!-- 系统信息管理 -->
            <el-sub-menu index="/system">
              <template #title>
                <el-icon><Tools /></el-icon>
                <span>系统信息管理</span>
              </template>
              <el-menu-item index="/college">
                <el-icon><HelpFilled /></el-icon>
                <span>学院管理</span>
              </el-menu-item>
              <el-menu-item index="/teacher">
                <el-icon><Avatar /></el-icon>
                <span>教师管理</span>
              </el-menu-item>
            </el-sub-menu>

            <!-- 数据统计管理 -->
            <el-sub-menu index="/report">
              <template #title>
                <el-icon><Histogram /></el-icon>
                <span>数据统计管理</span>
              </template>
              <el-menu-item index="/teaReport">
                <el-icon><InfoFilled /></el-icon>
                <span>教师信息统计</span>
              </el-menu-item>
              <el-menu-item index="/stuReport">
                <el-icon><Share /></el-icon>
                <span>学生信息统计</span>
              </el-menu-item>
              <el-menu-item index="/score">
                <el-icon><DataAnalysis /></el-icon>
                <span>成绩信息管理</span>
              </el-menu-item>
            </el-sub-menu>
          </el-menu>
        </el-aside>
        
        <el-main class="main-content">
          <!-- 展示路由所跳转的组件 -->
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

/* 顶部导航栏 */
.header {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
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
  background: linear-gradient(135deg, #f093fb 0%, #f5576c 100%);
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
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
}

:deep(.el-menu-item.is-active .el-icon) {
  color: white;
}

:deep(.el-sub-menu__title) {
  height: 50px;
  line-height: 50px;
  margin: 4px 8px;
  border-radius: 8px;
  transition: all 0.3s;
}

:deep(.el-sub-menu__title:hover) {
  background: #f5f7fa;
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
