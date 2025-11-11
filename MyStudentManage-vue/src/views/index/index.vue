<script setup>
import { ref, onMounted, onBeforeUnmount, nextTick } from 'vue'
import { ElMessage } from 'element-plus'
import { User, Avatar, School, Histogram, TrendCharts } from '@element-plus/icons-vue'
import { getCollegeCountApi, getTeacherCountApi, getStudentCountApi, getClassCountApi } from '@/api/index.js'
import * as echarts from 'echarts'

// 系统统计数据
const statistics = ref({
  studentCount: 0,
  teacherCount: 0,
  classCount: 0,
  collegeCount: 0
})

// 时间相关数据
const currentTime = ref('')
const currentDate = ref('')
const currentWeekday = ref('')
let timer = null

// 图表引用
const pieChartRef = ref(null)
const barChartRef = ref(null)
let pieChart = null
let barChart = null

// 更新时间
const updateTime = () => {
  const now = new Date()
  const weekdays = ['星期日', '星期一', '星期二', '星期三', '星期四', '星期五', '星期六']
  
  const year = now.getFullYear()
  const month = String(now.getMonth() + 1).padStart(2, '0')
  const day = String(now.getDate()).padStart(2, '0')
  currentDate.value = `${year}年${month}月${day}日`
  
  currentWeekday.value = weekdays[now.getDay()]
  
  const hours = String(now.getHours()).padStart(2, '0')
  const minutes = String(now.getMinutes()).padStart(2, '0')
  const seconds = String(now.getSeconds()).padStart(2, '0')
  currentTime.value = `${hours}:${minutes}:${seconds}`
}

// 获取统计数据
const getCollegeCount = async () => {
  try {
    const result = await getCollegeCountApi()
    if (result.code == 1) {
      statistics.value.collegeCount = result.data
    }
  } catch (error) {
    console.error('获取学院数量失败', error)
  }
}

const getTeacherCount = async () => {
  try {
    const result = await getTeacherCountApi()
    if (result.code == 1) {
      statistics.value.teacherCount = result.data
    }
  } catch (error) {
    console.error('获取教师数量失败', error)
  }
}

const getStudentCount = async () => {
  try {
    const result = await getStudentCountApi()
    if (result.code == 1) {
      statistics.value.studentCount = result.data
    }
  } catch (error) {
    console.error('获取学生数量失败', error)
  }
}

const getClassCount = async () => {
  try {
    const result = await getClassCountApi()
    if (result.code == 1) {
      statistics.value.classCount = result.data
    }
  } catch (error) {
    console.error('获取班级数量失败', error)
  }
}

// 初始化饼图
const initPieChart = () => {
  if (!pieChartRef.value) return
  
  if (pieChart) {
    pieChart.dispose()
  }
  
  pieChart = echarts.init(pieChartRef.value)
  
  const option = {
    title: {
      text: '系统数据分布',
      left: 'center',
      top: 10,
      textStyle: {
        fontSize: 16,
        fontWeight: 'bold'
      }
    },
    tooltip: {
      trigger: 'item',
      formatter: '{a} <br/>{b}: {c} ({d}%)'
    },
    legend: {
      bottom: 10,
      left: 'center'
    },
    series: [
      {
        name: '数据统计',
        type: 'pie',
        radius: ['40%', '70%'],
        avoidLabelOverlap: false,
        itemStyle: {
          borderRadius: 10,
          borderColor: '#fff',
          borderWidth: 2
        },
        label: {
          show: false,
          position: 'center'
        },
        emphasis: {
          label: {
            show: true,
            fontSize: 20,
            fontWeight: 'bold'
          }
        },
        labelLine: {
          show: false
        },
        data: [
          { 
            value: statistics.value.studentCount, 
            name: '学生',
            itemStyle: { color: '#409EFF' }
          },
          { 
            value: statistics.value.teacherCount, 
            name: '教师',
            itemStyle: { color: '#67C23A' }
          },
          { 
            value: statistics.value.classCount, 
            name: '班级',
            itemStyle: { color: '#E6A23C' }
          },
          { 
            value: statistics.value.collegeCount, 
            name: '学院',
            itemStyle: { color: '#F56C6C' }
          }
        ]
      }
    ]
  }
  
  pieChart.setOption(option)
}

// 初始化柱状图
const initBarChart = () => {
  if (!barChartRef.value) return
  
  if (barChart) {
    barChart.dispose()
  }
  
  barChart = echarts.init(barChartRef.value)
  
  const option = {
    title: {
      text: '系统数据概览',
      left: 'center',
      top: 10,
      textStyle: {
        fontSize: 16,
        fontWeight: 'bold'
      }
    },
    tooltip: {
      trigger: 'axis',
      axisPointer: {
        type: 'shadow'
      }
    },
    grid: {
      left: '3%',
      right: '4%',
      bottom: '3%',
      top: '15%',
      containLabel: true
    },
    xAxis: {
      type: 'category',
      data: ['学生', '教师', '班级', '学院'],
      axisLabel: {
        interval: 0
      }
    },
    yAxis: {
      type: 'value'
    },
    series: [
      {
        name: '数量',
        type: 'bar',
        data: [
          {
            value: statistics.value.studentCount,
            itemStyle: {
              color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
                { offset: 0, color: '#83bff6' },
                { offset: 1, color: '#188df0' }
              ])
            }
          },
          {
            value: statistics.value.teacherCount,
            itemStyle: {
              color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
                { offset: 0, color: '#85d87d' },
                { offset: 1, color: '#67C23A' }
              ])
            }
          },
          {
            value: statistics.value.classCount,
            itemStyle: {
              color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
                { offset: 0, color: '#f6bd60' },
                { offset: 1, color: '#E6A23C' }
              ])
            }
          },
          {
            value: statistics.value.collegeCount,
            itemStyle: {
              color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
                { offset: 0, color: '#ff9a9e' },
                { offset: 1, color: '#F56C6C' }
              ])
            }
          }
        ],
        barWidth: '50%',
        itemStyle: {
          borderRadius: [8, 8, 0, 0]
        },
        label: {
          show: true,
          position: 'top',
          formatter: '{c}',
          fontSize: 14,
          fontWeight: 'bold'
        }
      }
    ]
  }
  
  barChart.setOption(option)
}

// 初始化所有数据
const initData = async () => {
  await Promise.all([
    getCollegeCount(),
    getTeacherCount(),
    getStudentCount(),
    getClassCount()
  ])
  
  await nextTick()
  initPieChart()
  initBarChart()
}

// 生命周期
onMounted(() => {
  initData()
  updateTime()
  timer = setInterval(updateTime, 1000)
  
  // 监听窗口大小变化
  window.addEventListener('resize', () => {
    pieChart?.resize()
    barChart?.resize()
  })
})

onBeforeUnmount(() => {
  if (timer) {
    clearInterval(timer)
    timer = null
  }
  pieChart?.dispose()
  barChart?.dispose()
})
</script>

<template>
  <div class="dashboard-container">
    <!-- 欢迎横幅 -->
    <div class="welcome-banner">
      <div class="banner-content">
        <div class="banner-left">
          <h1 class="welcome-title">
            <el-icon class="title-icon"><TrendCharts /></el-icon>
            欢迎使用学生信息管理系统
          </h1>
          <p class="welcome-subtitle">高效管理学生、教师、班级和学院信息</p>
        </div>
        <div class="banner-right">
          <div class="time-display">
            <div class="date-info">
              <span class="date">{{ currentDate }}</span>
              <span class="weekday">{{ currentWeekday }}</span>
            </div>
            <div class="time-info">{{ currentTime }}</div>
          </div>
        </div>
      </div>
    </div>
    
    <!-- 统计卡片区域 -->
    <el-row :gutter="20" class="stats-row">
      <el-col :xs="12" :sm="12" :md="6" :lg="6">
        <el-card class="stat-card student-card" shadow="hover">
          <div class="card-content">
            <div class="card-icon-wrapper">
              <el-icon class="card-icon" :size="40"><User /></el-icon>
            </div>
            <div class="card-info">
              <div class="card-label">学生总数</div>
              <div class="card-value">{{ statistics.studentCount }}</div>
            </div>
          </div>
        </el-card>
      </el-col>
      
      <el-col :xs="12" :sm="12" :md="6" :lg="6">
        <el-card class="stat-card teacher-card" shadow="hover">
          <div class="card-content">
            <div class="card-icon-wrapper">
              <el-icon class="card-icon" :size="40"><Avatar /></el-icon>
            </div>
            <div class="card-info">
              <div class="card-label">教师总数</div>
              <div class="card-value">{{ statistics.teacherCount }}</div>
            </div>
          </div>
        </el-card>
      </el-col>
      
      <el-col :xs="12" :sm="12" :md="6" :lg="6">
        <el-card class="stat-card class-card" shadow="hover">
          <div class="card-content">
            <div class="card-icon-wrapper">
              <el-icon class="card-icon" :size="40"><School /></el-icon>
            </div>
            <div class="card-info">
              <div class="card-label">班级总数</div>
              <div class="card-value">{{ statistics.classCount }}</div>
            </div>
          </div>
        </el-card>
      </el-col>
      
      <el-col :xs="12" :sm="12" :md="6" :lg="6">
        <el-card class="stat-card college-card" shadow="hover">
          <div class="card-content">
            <div class="card-icon-wrapper">
              <el-icon class="card-icon" :size="40"><Histogram /></el-icon>
            </div>
            <div class="card-info">
              <div class="card-label">学院总数</div>
              <div class="card-value">{{ statistics.collegeCount }}</div>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>
    
    <!-- 图表区域 -->
    <el-row :gutter="20" class="charts-row">
      <el-col :xs="24" :sm="24" :md="12" :lg="12">
        <el-card class="chart-card" shadow="hover">
          <div ref="pieChartRef" class="chart-container"></div>
        </el-card>
      </el-col>
      <el-col :xs="24" :sm="24" :md="12" :lg="12">
        <el-card class="chart-card" shadow="hover">
          <div ref="barChartRef" class="chart-container"></div>
        </el-card>
      </el-col>
    </el-row>
    
    <!-- 快速访问区域 -->
    <el-card class="quick-access-card" shadow="hover">
      <template #header>
        <div class="card-header">
          <el-icon><TrendCharts /></el-icon>
          <span>快速访问</span>
        </div>
      </template>
      <div class="feature-links">
        <router-link to="/stu" class="feature-link">
          <div class="link-icon student-icon">
            <el-icon :size="32"><User /></el-icon>
          </div>
          <span class="link-text">学生管理</span>
        </router-link>
        <router-link to="/class" class="feature-link">
          <div class="link-icon class-icon">
            <el-icon :size="32"><School /></el-icon>
          </div>
          <span class="link-text">班级管理</span>
        </router-link>
        <router-link to="/teacher" class="feature-link">
          <div class="link-icon teacher-icon">
            <el-icon :size="32"><Avatar /></el-icon>
          </div>
          <span class="link-text">教师管理</span>
        </router-link>
        <router-link to="/college" class="feature-link">
          <div class="link-icon college-icon">
            <el-icon :size="32"><Histogram /></el-icon>
          </div>
          <span class="link-text">学院管理</span>
        </router-link>
      </div>
    </el-card>
  </div>
</template>

<style scoped>
/* 页面容器 */
.dashboard-container {
  padding: 24px;
  background: #f5f7fa;
  min-height: calc(100vh - 60px);
}

/* 欢迎横幅 */
.welcome-banner {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  border-radius: 16px;
  padding: 30px;
  margin-bottom: 24px;
  box-shadow: 0 8px 24px rgba(102, 126, 234, 0.3);
  animation: slideDown 0.5s ease-out;
}

@keyframes slideDown {
  from {
    opacity: 0;
    transform: translateY(-20px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
  }
}

.banner-content {
  display: flex;
  justify-content: space-between;
  align-items: center;
  color: white;
}

.banner-left {
  flex: 1;
}

.welcome-title {
  font-size: 28px;
  font-weight: bold;
  margin: 0 0 12px 0;
  display: flex;
  align-items: center;
  gap: 12px;
}

.title-icon {
  font-size: 32px;
}

.welcome-subtitle {
  font-size: 16px;
  margin: 0;
  opacity: 0.9;
}

.banner-right {
  margin-left: 40px;
}

.time-display {
  background: rgba(255, 255, 255, 0.2);
  backdrop-filter: blur(10px);
  padding: 20px 30px;
  border-radius: 12px;
  text-align: center;
}

.date-info {
  display: flex;
  gap: 12px;
  justify-content: center;
  margin-bottom: 12px;
  font-size: 16px;
  font-weight: 500;
}

.time-info {
  font-size: 32px;
  font-weight: bold;
  font-family: 'Courier New', monospace;
}

/* 统计卡片 */
.stats-row {
  margin-bottom: 24px;
}

.stat-card {
  border-radius: 12px;
  transition: all 0.3s;
  overflow: hidden;
}

.stat-card:hover {
  transform: translateY(-8px);
}

.card-content {
  display: flex;
  align-items: center;
  gap: 20px;
  padding: 10px;
}

.card-icon-wrapper {
  width: 70px;
  height: 70px;
  border-radius: 14px;
  display: flex;
  align-items: center;
  justify-content: center;
  flex-shrink: 0;
}

.student-card .card-icon-wrapper {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
}

.teacher-card .card-icon-wrapper {
  background: linear-gradient(135deg, #f093fb 0%, #f5576c 100%);
  color: white;
}

.class-card .card-icon-wrapper {
  background: linear-gradient(135deg, #4facfe 0%, #00f2fe 100%);
  color: white;
}

.college-card .card-icon-wrapper {
  background: linear-gradient(135deg, #43e97b 0%, #38f9d7 100%);
  color: white;
}

.card-info {
  flex: 1;
}

.card-label {
  font-size: 14px;
  color: #909399;
  margin-bottom: 8px;
}

.card-value {
  font-size: 32px;
  font-weight: bold;
  color: #303133;
}

/* 图表区域 */
.charts-row {
  margin-bottom: 24px;
}

.chart-card {
  border-radius: 12px;
  transition: all 0.3s;
  margin-bottom: 20px;
}

.chart-card:hover {
  transform: translateY(-4px);
}

.chart-container {
  width: 100%;
  height: 350px;
}

/* 快速访问 */
.quick-access-card {
  border-radius: 12px;
}

.card-header {
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 18px;
  font-weight: bold;
  color: #303133;
}

.feature-links {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 20px;
  padding: 10px 0;
}

.feature-link {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 12px;
  padding: 24px;
  border-radius: 12px;
  text-decoration: none;
  transition: all 0.3s;
  background: #f5f7fa;
}

.feature-link:hover {
  transform: translateY(-4px);
  box-shadow: 0 8px 16px rgba(0, 0, 0, 0.1);
}

.link-icon {
  width: 64px;
  height: 64px;
  border-radius: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: white;
}

.student-icon {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
}

.class-icon {
  background: linear-gradient(135deg, #4facfe 0%, #00f2fe 100%);
}

.teacher-icon {
  background: linear-gradient(135deg, #f093fb 0%, #f5576c 100%);
}

.college-icon {
  background: linear-gradient(135deg, #43e97b 0%, #38f9d7 100%);
}

.link-text {
  font-size: 16px;
  font-weight: 500;
  color: #303133;
}

/* 响应式设计 */
@media (max-width: 1200px) {
  .feature-links {
    grid-template-columns: repeat(2, 1fr);
  }
}

@media (max-width: 768px) {
  .dashboard-container {
    padding: 12px;
  }

  .banner-content {
    flex-direction: column;
    gap: 20px;
  }

  .banner-right {
    margin-left: 0;
    width: 100%;
  }

  .welcome-title {
    font-size: 22px;
  }

  .time-info {
    font-size: 24px;
  }

  .feature-links {
    grid-template-columns: repeat(2, 1fr);
    gap: 12px;
  }

  .feature-link {
    padding: 16px;
  }

  .link-icon {
    width: 48px;
    height: 48px;
  }

  .link-text {
    font-size: 14px;
  }

  .chart-container {
    height: 280px;
  }

  .card-value {
    font-size: 24px;
  }
}
</style>