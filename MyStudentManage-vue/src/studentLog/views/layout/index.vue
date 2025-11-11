<script setup>
import {ref ,onMounted} from 'vue'
import {ElMessageBox,ElMessage} from 'element-plus'
import {useRouter} from 'vue-router'
import { UserFilled, HomeFilled, DataAnalysis, SwitchButton } from '@element-plus/icons-vue'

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
  ElMessageBox.confirm('您确认退出登录吗？','提示',
    {confirmButtonText: '确认',cancelButtonText: '取消', type: 'warning'}
  ).then(async() => {//点击确定执行的函数
      ElMessage.success('退出成功！')
      //清除本地存储的token
      localStorage.removeItem('studentToken')
      //跳转到学生登录页面
      router.push('/student/login')
    }).catch(() => {//点击取消执行的函数
      ElMessage.info('您已经取消了退出操作！')
    })
}

</script>

<template>
  <div class="common-layout">
    <el-container>
      <!-- Header 区域 -->
      <el-header class="header">
        <span class="title">学生信息管理系统</span>
        <span class="right_tool">
          <!-- 将a链接变成死链接；并绑定一个点击事件-->
          <a href="javascript:;" @click="logout">
            <el-icon><SwitchButton /></el-icon> 退出登录【{{user}}】
          </a>
        </span>
      </el-header>
      
      <el-container>
        <!-- 左侧菜单 -->
        <el-aside width="200px" class="aside">
          <el-menu router>
            <!-- 个人信息菜单 -->
            <el-menu-item index="/student/info">
              <el-icon><UserFilled /></el-icon> 个人信息
            </el-menu-item>
            
            <!-- 班级信息菜单 -->
            <el-menu-item index="/student/class">
              <el-icon><HomeFilled /></el-icon> 班级信息
            </el-menu-item>

            <!-- 成绩信息菜单 -->
            <el-menu-item index="/student/score">
              <el-icon><DataAnalysis /></el-icon> 成绩信息
            </el-menu-item>
          </el-menu>
        </el-aside>
        
        <el-main>
          <!-- 展示路由所跳转的组件-->
          <router-view></router-view>
        </el-main>
      </el-container>
      
    </el-container>
  </div>
</template>

<style scoped>
.header {
  background-image: linear-gradient(to right, #00547d, #007fa4, #00aaa0, #00d072, #a8eb12);
}

.title {
  color: white;
  font-size: 40px;
  font-family: 楷体;
  line-height: 60px;
  font-weight: bolder;
}

.right_tool{
  float: right;
  line-height: 60px;
}

a {
  color: white;
  text-decoration: none;
}

.aside {
  width: 220px;
  border-right: 1px solid #ccc;
  height: 730px;
}
</style>