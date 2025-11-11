import { createRouter, createWebHistory } from 'vue-router'

import IndexView from '../views/index/index.vue'
import ClassView from '../views/class/index.vue'
import CollegeView from '../views/college/index.vue'
import LayoutView from '../views/layout/index.vue'
import TeacherView from '../views/teacher/index.vue'
import StudentView from '../views/student/index.vue'
import LoginView from '../views/login/index.vue'
import StuReportView from '../views/report/stu/index.vue'
import TeaReportView from '../views/report/teacher/index.vue'
import ScoreView from '../views/score/index.vue'

// 学生端组件导入
import StudentLoginView from '../studentLog/views/login/index.vue'
import StudentLayoutView from '../studentLog/views/layout/index.vue'
import StudentInfoView from '../studentLog/views/info/index.vue'
import StudentClassView from '../studentLog/views/class/index.vue'
import StudentScoreView from '../studentLog/views/score/index.vue'


const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    {
      path: '/',
      name: 'layout',
      component: LayoutView,
      redirect: '/index',//重定向到首页
      //使用嵌套路由的方式来实现布局
      children: [
        {path: 'index',name: 'index',component: IndexView},
        {path: 'class',name: 'class',component: ClassView},
        {path: 'stu',name: 'stu',component: StudentView},
        {path: 'college',name: 'college',component: CollegeView},
        {path: 'teacher',name: 'teacher',component: TeacherView},
        {path: 'teaReport',name: 'teaReport',component: TeaReportView},
        {path: 'stuReport',name: 'stuReport',component: StuReportView},
        {path: 'score',name: 'score',component: ScoreView},
      ]
    },
    {path: '/login',name: 'login',component: LoginView},
    // 学生端路由
    {path: '/student/login',name: 'studentLogin',component: StudentLoginView},
    {
      path: '/student',
      name: 'studentLayout',
      component: StudentLayoutView,
      redirect: '/student/info',//重定向到学生个人信息页面
      //使用嵌套路由的方式来实现学生端布局
      children: [
        {path: 'info',name: 'studentInfo',component: StudentInfoView},
        {path: 'class',name: 'studentClass',component: StudentClassView},
        {path: 'score',name: 'studentScore',component: StudentScoreView},
      ]
    },
  ]
})

export default router
