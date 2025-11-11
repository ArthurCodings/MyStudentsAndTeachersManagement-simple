<script setup>
import { ref, onMounted } from 'vue'
import { getStudentInfoApi } from '@/studentLog/api/student'
import { ElMessage } from 'element-plus'
import { User, Phone, Location, School, Calendar, Warning } from '@element-plus/icons-vue'

// 学生信息数据
const studentInfo = ref({})
const loading = ref(false)

// 获取学生个人信息
const getStudentInfo = async () => {
  loading.value = true
  try {
    const result = await getStudentInfoApi()
    if (result.code === 1) {
      studentInfo.value = result.data
    } else {
      ElMessage.error(result.msg)
    }
  } catch (error) {
    ElMessage.error('获取个人信息失败')
  } finally {
    loading.value = false
  }
}

// 性别转换
const getGenderText = (gender) => {
  return gender === 1 ? '男' : '女'
}

// 页面加载时获取信息
onMounted(() => {
  getStudentInfo()
})
</script>

<template>
  <div class="student-info-page">
    <div class="page-header">
      <h2>
        <el-icon><User /></el-icon>
        个人信息
      </h2>
      <el-button type="primary" :icon="User" @click="getStudentInfo" :loading="loading">
        刷新信息
      </el-button>
    </div>

    <div class="info-container" v-loading="loading">
      <el-row :gutter="20" v-if="studentInfo.id">
        <!-- 基本信息卡片 -->
        <el-col :xs="24" :sm="24" :md="12" :lg="12">
          <el-card class="info-card" shadow="hover">
            <template #header>
              <div class="card-title">
                <el-icon color="#409EFF"><User /></el-icon>
                <span>基本信息</span>
              </div>
            </template>
            <el-descriptions :column="1" border>
              <el-descriptions-item>
                <template #label>
                  <el-icon><User /></el-icon>
                  姓名
                </template>
                <span class="info-value highlight">{{ studentInfo.name }}</span>
              </el-descriptions-item>
              <el-descriptions-item>
                <template #label>
                  <el-icon><User /></el-icon>
                  学号
                </template>
                <el-tag type="primary" effect="plain">{{ studentInfo.studentId }}</el-tag>
              </el-descriptions-item>
              <el-descriptions-item>
                <template #label>
                  <el-icon><User /></el-icon>
                  性别
                </template>
                <el-tag :type="studentInfo.gender === 1 ? 'primary' : 'danger'" effect="light">
                  {{ getGenderText(studentInfo.gender) }}
                </el-tag>
              </el-descriptions-item>
              <el-descriptions-item>
                <template #label>
                  <el-icon><Phone /></el-icon>
                  手机号
                </template>
                <span class="info-value">{{ studentInfo.phone }}</span>
              </el-descriptions-item>
            </el-descriptions>
          </el-card>
        </el-col>

        <!-- 班级信息卡片 -->
        <el-col :xs="24" :sm="24" :md="12" :lg="12">
          <el-card class="info-card" shadow="hover">
            <template #header>
              <div class="card-title">
                <el-icon color="#67C23A"><School /></el-icon>
                <span>班级信息</span>
              </div>
            </template>
            <el-descriptions :column="1" border>
              <el-descriptions-item>
                <template #label>
                  <el-icon><School /></el-icon>
                  所在班级
                </template>
                <span class="info-value class-name">{{ studentInfo.className }}</span>
              </el-descriptions-item>
              <el-descriptions-item>
                <template #label>
                  <el-icon><Location /></el-icon>
                  联系地址
                </template>
                <span class="info-value">{{ studentInfo.address }}</span>
              </el-descriptions-item>
            </el-descriptions>
          </el-card>
        </el-col>

        <!-- 考勤统计卡片 -->
        <el-col :xs="24" :sm="24" :md="12" :lg="12">
          <el-card class="info-card stat-card" shadow="hover">
            <template #header>
              <div class="card-title">
                <el-icon color="#E6A23C"><Warning /></el-icon>
                <span>考勤统计</span>
              </div>
            </template>
            <div class="stat-content">
              <div class="stat-item">
                <div class="stat-icon absence">
                  <el-icon :size="32"><Warning /></el-icon>
                </div>
                <div class="stat-info">
                  <div class="stat-label">旷课次数</div>
                  <div class="stat-value absence-value">{{ studentInfo.absenceCount }} 次</div>
                </div>
              </div>
              <el-divider />
              <div class="stat-item">
                <div class="stat-icon demerit">
                  <el-icon :size="32"><Warning /></el-icon>
                </div>
                <div class="stat-info">
                  <div class="stat-label">违纪扣分</div>
                  <div class="stat-value demerit-value">{{ studentInfo.demeritScore }} 分</div>
                </div>
              </div>
            </div>
          </el-card>
        </el-col>

        <!-- 时间信息卡片 -->
        <el-col :xs="24" :sm="24" :md="12" :lg="12">
          <el-card class="info-card" shadow="hover">
            <template #header>
              <div class="card-title">
                <el-icon color="#909399"><Calendar /></el-icon>
                <span>时间信息</span>
              </div>
            </template>
            <el-descriptions :column="1" border>
              <el-descriptions-item>
                <template #label>
                  <el-icon><Calendar /></el-icon>
                  创建时间
                </template>
                <span class="info-value">{{ studentInfo.createdTime }}</span>
              </el-descriptions-item>
              <el-descriptions-item>
                <template #label>
                  <el-icon><Calendar /></el-icon>
                  更新时间
                </template>
                <span class="info-value">{{ studentInfo.updatedTime }}</span>
              </el-descriptions-item>
            </el-descriptions>
          </el-card>
        </el-col>
      </el-row>
      
      <div v-else class="no-data">
        <el-empty description="暂无个人信息" :image-size="200"></el-empty>
      </div>
    </div>
  </div>
</template>

<style scoped>
.student-info-page {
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

.info-container {
  min-height: 400px;
}

.info-card {
  margin-bottom: 20px;
  border-radius: 8px;
  transition: all 0.3s;
}

.info-card:hover {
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

.info-value {
  font-size: 14px;
  color: #606266;
}

.info-value.highlight {
  font-size: 16px;
  font-weight: bold;
  color: #409EFF;
}

.info-value.class-name {
  font-weight: bold;
  color: #67C23A;
}

/* 统计卡片样式 */
.stat-card {
  height: calc(100% - 20px);
}

.stat-content {
  padding: 10px 0;
}

.stat-item {
  display: flex;
  align-items: center;
  gap: 20px;
  padding: 10px;
}

.stat-icon {
  width: 64px;
  height: 64px;
  border-radius: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
  flex-shrink: 0;
}

.stat-icon.absence {
  background: linear-gradient(135deg, #FFF4E6 0%, #FFE7BA 100%);
  color: #E6A23C;
}

.stat-icon.demerit {
  background: linear-gradient(135deg, #FEF0F0 0%, #FCD3D3 100%);
  color: #F56C6C;
}

.stat-info {
  flex: 1;
}

.stat-label {
  font-size: 14px;
  color: #909399;
  margin-bottom: 8px;
}

.stat-value {
  font-size: 28px;
  font-weight: bold;
}

.absence-value {
  color: #E6A23C;
}

.demerit-value {
  color: #F56C6C;
}

.no-data {
  text-align: center;
  padding: 80px 0;
  background: white;
  border-radius: 8px;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .student-info-page {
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
}

/* 描述列表样式优化 */
:deep(.el-descriptions__label) {
  width: 120px;
  font-weight: 500;
}

:deep(.el-descriptions__content) {
  font-weight: 400;
}
</style>
