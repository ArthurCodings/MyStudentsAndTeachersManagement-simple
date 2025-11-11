<template>
  <div class="score-page">
    <div class="page-header">
      <h2>
        <el-icon><TrendCharts /></el-icon>
        我的成绩
      </h2>
      <el-button type="primary" :icon="Refresh" @click="getStudentScores" :loading="loading">
        刷新数据
      </el-button>
    </div>

    <div class="score-container" v-loading="loading">
      <div v-if="scoreList.length > 0">
        <!-- 成绩统计卡片 -->
        <el-row :gutter="20" class="stats-row">
          <el-col :xs="12" :sm="12" :md="6" :lg="6">
            <el-card class="stat-card" shadow="hover">
              <div class="stat-item">
                <div class="stat-icon total">
                  <el-icon :size="28"><TrendCharts /></el-icon>
                </div>
                <div class="stat-info">
                  <div class="stat-label">最高总分</div>
                  <div class="stat-value">{{ maxTotalScore }}</div>
                </div>
              </div>
            </el-card>
          </el-col>
          <el-col :xs="12" :sm="12" :md="6" :lg="6">
            <el-card class="stat-card" shadow="hover">
              <div class="stat-item">
                <div class="stat-icon average">
                  <el-icon :size="28"><DataAnalysis /></el-icon>
                </div>
                <div class="stat-info">
                  <div class="stat-label">最高平均分</div>
                  <div class="stat-value">{{ maxAverageScore }}</div>
                </div>
              </div>
            </el-card>
          </el-col>
          <el-col :xs="12" :sm="12" :md="6" :lg="6">
            <el-card class="stat-card" shadow="hover">
              <div class="stat-item">
                <div class="stat-icon exam">
                  <el-icon :size="28"><Document /></el-icon>
                </div>
                <div class="stat-info">
                  <div class="stat-label">考试次数</div>
                  <div class="stat-value">{{ scoreList.length }}</div>
                </div>
              </div>
            </el-card>
          </el-col>
          <el-col :xs="12" :sm="12" :md="6" :lg="6">
            <el-card class="stat-card" shadow="hover">
              <div class="stat-item">
                <div class="stat-icon trend">
                  <el-icon :size="28"><TrendCharts /></el-icon>
                </div>
                <div class="stat-info">
                  <div class="stat-label">总分趋势</div>
                  <div class="stat-value trend-text" :class="trendClass">
                    {{ trendText }}
                  </div>
                </div>
              </div>
            </el-card>
          </el-col>
        </el-row>

        <!-- 图表区域 -->
        <el-row :gutter="20" class="charts-row">
          <el-col :xs="24" :sm="24" :md="12" :lg="12">
            <el-card class="chart-card" shadow="hover">
              <template #header>
                <div class="card-title">
                  <el-icon color="#409EFF"><TrendCharts /></el-icon>
                  <span>成绩趋势图</span>
                </div>
              </template>
              <div ref="trendChartRef" class="chart-container"></div>
            </el-card>
          </el-col>
          <el-col :xs="24" :sm="24" :md="12" :lg="12">
            <el-card class="chart-card" shadow="hover">
              <template #header>
                <div class="card-title">
                  <el-icon color="#67C23A"><Histogram /></el-icon>
                  <span>各科成绩对比（最近一次）</span>
                </div>
              </template>
              <div ref="subjectChartRef" class="chart-container"></div>
            </el-card>
          </el-col>
        </el-row>

        <!-- 成绩表格 -->
        <el-card class="table-card" shadow="hover">
          <template #header>
            <div class="card-title">
              <el-icon color="#E6A23C"><Document /></el-icon>
              <span>成绩详情</span>
            </div>
          </template>
          <el-table
            :data="scoreList"
            style="width: 100%"
            border
            stripe
            :header-cell-style="{ background: '#f5f7fa', color: '#606266' }">
            <el-table-column prop="examDate" label="考试日期" width="120" align="center" fixed></el-table-column>
            <el-table-column prop="className" label="班级" width="180" align="center"></el-table-column>
            <el-table-column prop="chinese" label="语文" width="80" align="center">
              <template #default="{ row }">
                <el-tag :type="getScoreType(row.chinese)" effect="plain">{{ row.chinese }}</el-tag>
              </template>
            </el-table-column>
            <el-table-column prop="math" label="数学" width="80" align="center">
              <template #default="{ row }">
                <el-tag :type="getScoreType(row.math)" effect="plain">{{ row.math }}</el-tag>
              </template>
            </el-table-column>
            <el-table-column prop="english" label="英语" width="80" align="center">
              <template #default="{ row }">
                <el-tag :type="getScoreType(row.english)" effect="plain">{{ row.english }}</el-tag>
              </template>
            </el-table-column>
            <el-table-column prop="physics" label="物理" width="80" align="center">
              <template #default="{ row }">
                <el-tag :type="getScoreType(row.physics)" effect="plain">{{ row.physics }}</el-tag>
              </template>
            </el-table-column>
            <el-table-column prop="chemistry" label="化学" width="80" align="center">
              <template #default="{ row }">
                <el-tag :type="getScoreType(row.chemistry)" effect="plain">{{ row.chemistry }}</el-tag>
              </template>
            </el-table-column>
            <el-table-column prop="biology" label="生物" width="80" align="center">
              <template #default="{ row }">
                <el-tag :type="getScoreType(row.biology)" effect="plain">{{ row.biology }}</el-tag>
              </template>
            </el-table-column>
            <el-table-column prop="totalScore" label="总分" width="100" align="center" sortable>
              <template #default="{ row }">
                <span class="total-score">{{ row.totalScore }}</span>
              </template>
            </el-table-column>
            <el-table-column prop="averageScore" label="平均分" width="100" align="center" sortable>
              <template #default="{ row }">
                <span class="average-score">{{ row.averageScore }}</span>
              </template>
            </el-table-column>
            <el-table-column prop="remark" label="备注" min-width="150" align="center"></el-table-column>
          </el-table>
        </el-card>
      </div>

      <!-- 空数据提示 -->
      <div v-else class="no-data">
        <el-empty description="暂无成绩数据" :image-size="200">
          <el-button type="primary" @click="getStudentScores">刷新数据</el-button>
        </el-empty>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted, computed, nextTick } from 'vue'
import { getStudentScoresApi } from '@/studentLog/api/score'
import { ElMessage } from 'element-plus'
import { TrendCharts, DataAnalysis, Document, Histogram, Refresh } from '@element-plus/icons-vue'
import * as echarts from 'echarts'

// 成绩列表
const scoreList = ref([])
// 加载状态
const loading = ref(false)
// 图表引用
const trendChartRef = ref(null)
const subjectChartRef = ref(null)
let trendChart = null
let subjectChart = null

// 计算最高总分
const maxTotalScore = computed(() => {
  if (scoreList.value.length === 0) return 0
  return Math.max(...scoreList.value.map(item => item.totalScore))
})

// 计算最高平均分
const maxAverageScore = computed(() => {
  if (scoreList.value.length === 0) return 0
  return Math.max(...scoreList.value.map(item => item.averageScore)).toFixed(2)
})

// 计算趋势
const trendText = computed(() => {
  if (scoreList.value.length < 2) return '-'
  const first = scoreList.value[0].totalScore
  const last = scoreList.value[scoreList.value.length - 1].totalScore
  if (last > first) return '↑ 上升'
  if (last < first) return '↓ 下降'
  return '→ 持平'
})

const trendClass = computed(() => {
  if (scoreList.value.length < 2) return ''
  const first = scoreList.value[0].totalScore
  const last = scoreList.value[scoreList.value.length - 1].totalScore
  if (last > first) return 'trend-up'
  if (last < first) return 'trend-down'
  return 'trend-stable'
})

// 根据分数返回标签类型
const getScoreType = (score) => {
  if (score >= 90) return 'success'
  if (score >= 80) return ''
  if (score >= 60) return 'warning'
  return 'danger'
}

// 初始化成绩趋势图
const initTrendChart = () => {
  if (!trendChartRef.value) return
  
  if (trendChart) {
    trendChart.dispose()
  }
  
  trendChart = echarts.init(trendChartRef.value)
  
  const dates = scoreList.value.map(item => item.examDate)
  const totalScores = scoreList.value.map(item => item.totalScore)
  const averageScores = scoreList.value.map(item => item.averageScore)
  
  const option = {
    tooltip: {
      trigger: 'axis',
      axisPointer: {
        type: 'cross'
      }
    },
    legend: {
      data: ['总分', '平均分'],
      top: 10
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
      boundaryGap: false,
      data: dates,
      axisLabel: {
        rotate: 45
      }
    },
    yAxis: {
      type: 'value',
      name: '分数'
    },
    series: [
      {
        name: '总分',
        type: 'line',
        smooth: true,
        data: totalScores,
        itemStyle: {
          color: '#409EFF'
        },
        areaStyle: {
          color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
            { offset: 0, color: 'rgba(64, 158, 255, 0.3)' },
            { offset: 1, color: 'rgba(64, 158, 255, 0.05)' }
          ])
        }
      },
      {
        name: '平均分',
        type: 'line',
        smooth: true,
        data: averageScores,
        itemStyle: {
          color: '#67C23A'
        },
        areaStyle: {
          color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
            { offset: 0, color: 'rgba(103, 194, 58, 0.3)' },
            { offset: 1, color: 'rgba(103, 194, 58, 0.05)' }
          ])
        }
      }
    ]
  }
  
  trendChart.setOption(option)
}

// 初始化各科成绩对比图
const initSubjectChart = () => {
  if (!subjectChartRef.value || scoreList.value.length === 0) return
  
  if (subjectChart) {
    subjectChart.dispose()
  }
  
  subjectChart = echarts.init(subjectChartRef.value)
  
  // 使用最近一次考试的成绩
  const latestScore = scoreList.value[scoreList.value.length - 1]
  
  const subjects = ['语文', '数学', '英语', '物理', '化学', '生物']
  const scores = [
    latestScore.chinese,
    latestScore.math,
    latestScore.english,
    latestScore.physics,
    latestScore.chemistry,
    latestScore.biology
  ]
  
  const option = {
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
      top: '10%',
      containLabel: true
    },
    xAxis: {
      type: 'category',
      data: subjects,
      axisLabel: {
        interval: 0
      }
    },
    yAxis: {
      type: 'value',
      name: '分数',
      max: 100
    },
    series: [
      {
        name: '成绩',
        type: 'bar',
        data: scores,
        itemStyle: {
          color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
            { offset: 0, color: '#83bff6' },
            { offset: 0.5, color: '#188df0' },
            { offset: 1, color: '#188df0' }
          ]),
          borderRadius: [8, 8, 0, 0]
        },
        label: {
          show: true,
          position: 'top',
          formatter: '{c}',
          fontSize: 12,
          fontWeight: 'bold'
        },
        barWidth: '50%'
      }
    ]
  }
  
  subjectChart.setOption(option)
}

// 获取学生成绩列表
const getStudentScores = async () => {
  try {
    loading.value = true
    const res = await getStudentScoresApi()
    if (res.code === 1) {
      scoreList.value = res.data
      // 等待 DOM 更新后初始化图表
      await nextTick()
      if (scoreList.value.length > 0) {
        initTrendChart()
        initSubjectChart()
      }
    } else {
      ElMessage.error(res.msg || '获取成绩失败')
    }
  } catch (error) {
    ElMessage.error('获取成绩失败：' + error.message)
  } finally {
    loading.value = false
  }
}

// 页面加载时获取成绩数据
onMounted(() => {
  getStudentScores()
  
  // 监听窗口大小变化，重新渲染图表
  window.addEventListener('resize', () => {
    trendChart?.resize()
    subjectChart?.resize()
  })
})
</script>

<style scoped>
.score-page {
  padding: 24px;
  background: #f5f7fa;
  min-height: calc(100vh - 60px);
}

.page-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 24px;
  padding: 20px;
  background: white;
  border-radius: 8px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
}

.page-header h2 {
  margin: 0;
  font-size: 24px;
  color: #303133;
  display: flex;
  align-items: center;
  gap: 8px;
}

.score-container {
  min-height: 400px;
}

/* 统计卡片 */
.stats-row {
  margin-bottom: 20px;
}

.stat-card {
  border-radius: 8px;
  transition: all 0.3s;
}

.stat-card:hover {
  transform: translateY(-4px);
}

.stat-item {
  display: flex;
  align-items: center;
  gap: 16px;
}

.stat-icon {
  width: 56px;
  height: 56px;
  border-radius: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
  flex-shrink: 0;
}

.stat-icon.total {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
}

.stat-icon.average {
  background: linear-gradient(135deg, #f093fb 0%, #f5576c 100%);
  color: white;
}

.stat-icon.exam {
  background: linear-gradient(135deg, #4facfe 0%, #00f2fe 100%);
  color: white;
}

.stat-icon.trend {
  background: linear-gradient(135deg, #43e97b 0%, #38f9d7 100%);
  color: white;
}

.stat-info {
  flex: 1;
}

.stat-label {
  font-size: 14px;
  color: #909399;
  margin-bottom: 6px;
}

.stat-value {
  font-size: 24px;
  font-weight: bold;
  color: #303133;
}

.trend-text {
  font-size: 20px;
}

.trend-up {
  color: #67C23A;
}

.trend-down {
  color: #F56C6C;
}

.trend-stable {
  color: #909399;
}

/* 图表卡片 */
.charts-row {
  margin-bottom: 20px;
}

.chart-card {
  border-radius: 8px;
  transition: all 0.3s;
  margin-bottom: 20px;
}

.chart-card:hover {
  transform: translateY(-4px);
}

.card-title {
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 16px;
  font-weight: bold;
  color: #303133;
}

.chart-container {
  width: 100%;
  height: 350px;
}

/* 表格卡片 */
.table-card {
  border-radius: 8px;
  margin-bottom: 20px;
}

.total-score {
  font-size: 16px;
  font-weight: bold;
  color: #409EFF;
}

.average-score {
  font-size: 16px;
  font-weight: bold;
  color: #67C23A;
}

.no-data {
  text-align: center;
  padding: 80px 0;
  background: white;
  border-radius: 8px;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .score-page {
    padding: 12px;
  }
  
  .page-header {
    flex-direction: column;
    gap: 12px;
    text-align: center;
  }
  
  .page-header h2 {
    justify-content: center;
  }

  .chart-container {
    height: 280px;
  }

  .stat-value {
    font-size: 20px;
  }
}

/* 表格样式优化 */
:deep(.el-table) {
  font-size: 14px;
}

:deep(.el-table th) {
  font-weight: 600;
}

:deep(.el-table td) {
  padding: 12px 0;
}
</style>