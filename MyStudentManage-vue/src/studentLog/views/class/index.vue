<script setup>
import { ref, onMounted } from 'vue'
import { getStudentClassApi } from '@/studentLog/api/student'
import { ElMessage } from 'element-plus'
import { School, Location, User, Calendar, Document, Clock } from '@element-plus/icons-vue'

// 班级信息数据
const classInfo = ref({})
const loading = ref(false)

// 获取学生班级信息
const getClassInfo = async () => {
  loading.value = true
  try {
    const result = await getStudentClassApi()
    if (result.code === 1) {
      classInfo.value = result.data
    } else {
      ElMessage.error(result.msg)
    }
  } catch (error) {
    ElMessage.error('获取班级信息失败')
  } finally {
    loading.value = false
  }
}

// 格式化科目显示
const formatSubjects = (subjects) => {
  if (!subjects) return []
  return subjects.split(',')
}

// 页面加载时获取信息
onMounted(() => {
  getClassInfo()
})
</script>

<template>
  <div class="class-info-page">
    <div class="page-header">
      <h2>
        <el-icon><School /></el-icon>
        班级信息
      </h2>
      <el-button type="primary" :icon="School" @click="getClassInfo" :loading="loading">
        刷新信息
      </el-button>
    </div>

    <div class="info-container" v-loading="loading">
      <div v-if="classInfo.id">
        <!-- 班级概览卡片 -->
        <el-card class="overview-card" shadow="hover">
          <div class="class-overview">
            <div class="class-icon">
              <el-icon :size="60" color="#409EFF"><School /></el-icon>
            </div>
            <div class="class-main-info">
              <h1 class="class-name">{{ classInfo.name }}</h1>
              <div class="class-meta">
                <el-tag :type="classInfo.statu === '进行中' ? 'success' : 'info'" size="large" effect="dark">
                  {{ classInfo.statu }}
                </el-tag>
                <span class="classroom">
                  <el-icon><Location /></el-icon>
                  {{ classInfo.classroom }}
                </span>
              </div>
            </div>
          </div>
        </el-card>

        <el-row :gutter="20" class="info-cards">
          <!-- 教师信息卡片 -->
          <el-col :xs="24" :sm="24" :md="12" :lg="12">
            <el-card class="info-card" shadow="hover">
              <template #header>
                <div class="card-title">
                  <el-icon color="#67C23A"><User /></el-icon>
                  <span>教师信息</span>
                </div>
              </template>
              <el-descriptions :column="1" border>
                <el-descriptions-item>
                  <template #label>
                    <el-icon><User /></el-icon>
                    班主任
                  </template>
                  <div class="teacher-info">
                    <el-avatar :size="32" style="background-color: #67C23A;">
                      {{ classInfo.headTeacher?.charAt(0) }}
                    </el-avatar>
                    <span class="teacher-name">{{ classInfo.headTeacher }}</span>
                  </div>
                </el-descriptions-item>
              </el-descriptions>
            </el-card>
          </el-col>

          <!-- 时间信息卡片 -->
          <el-col :xs="24" :sm="24" :md="12" :lg="12">
            <el-card class="info-card" shadow="hover">
              <template #header>
                <div class="card-title">
                  <el-icon color="#E6A23C"><Calendar /></el-icon>
                  <span>课程时间</span>
                </div>
              </template>
              <el-descriptions :column="1" border>
                <el-descriptions-item>
                  <template #label>
                    <el-icon><Clock /></el-icon>
                    开课时间
                  </template>
                  <span class="date-value">{{ classInfo.startDate }}</span>
                </el-descriptions-item>
                <el-descriptions-item>
                  <template #label>
                    <el-icon><Clock /></el-icon>
                    结课时间
                  </template>
                  <span class="date-value">{{ classInfo.endDate }}</span>
                </el-descriptions-item>
              </el-descriptions>
            </el-card>
          </el-col>

          <!-- 授课科目卡片 -->
          <el-col :xs="24" :sm="24" :md="24" :lg="24">
            <el-card class="info-card subjects-card" shadow="hover">
              <template #header>
                <div class="card-title">
                  <el-icon color="#F56C6C"><Document /></el-icon>
                  <span>授课科目</span>
                </div>
              </template>
              <div class="subjects-content">
                <el-tag
                  v-for="(subject, index) in formatSubjects(classInfo.subjects)"
                  :key="index"
                  size="large"
                  effect="plain"
                  :type="['primary', 'success', 'warning', 'danger', 'info'][index % 5]"
                  class="subject-tag"
                >
                  {{ subject }}
                </el-tag>
                <el-empty v-if="formatSubjects(classInfo.subjects).length === 0" description="暂无科目信息" :image-size="80"></el-empty>
              </div>
            </el-card>
          </el-col>

          <!-- 系统信息卡片 -->
          <el-col :xs="24" :sm="24" :md="24" :lg="24">
            <el-card class="info-card" shadow="hover">
              <template #header>
                <div class="card-title">
                  <el-icon color="#909399"><Calendar /></el-icon>
                  <span>系统信息</span>
                </div>
              </template>
              <el-descriptions :column="2" border>
                <el-descriptions-item>
                  <template #label>
                    <el-icon><Calendar /></el-icon>
                    创建时间
                  </template>
                  <span class="info-value">{{ classInfo.createdTime }}</span>
                </el-descriptions-item>
                <el-descriptions-item>
                  <template #label>
                    <el-icon><Calendar /></el-icon>
                    更新时间
                  </template>
                  <span class="info-value">{{ classInfo.updatedTime }}</span>
                </el-descriptions-item>
              </el-descriptions>
            </el-card>
          </el-col>
        </el-row>
      </div>
      
      <div v-else class="no-data">
        <el-empty description="暂无班级信息" :image-size="200"></el-empty>
      </div>
    </div>
  </div>
</template>

<style scoped>
.class-info-page {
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

/* 班级概览卡片 */
.overview-card {
  margin-bottom: 20px;
  border-radius: 8px;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
}

.overview-card :deep(.el-card__body) {
  padding: 30px;
}

.class-overview {
  display: flex;
  align-items: center;
  gap: 30px;
}

.class-icon {
  width: 100px;
  height: 100px;
  background: rgba(255, 255, 255, 0.2);
  border-radius: 20px;
  display: flex;
  align-items: center;
  justify-content: center;
  flex-shrink: 0;
}

.class-main-info {
  flex: 1;
}

.class-name {
  margin: 0 0 16px 0;
  font-size: 32px;
  font-weight: bold;
  color: white;
}

.class-meta {
  display: flex;
  align-items: center;
  gap: 16px;
  flex-wrap: wrap;
}

.classroom {
  display: flex;
  align-items: center;
  gap: 6px;
  font-size: 16px;
  color: rgba(255, 255, 255, 0.9);
  background: rgba(255, 255, 255, 0.2);
  padding: 8px 16px;
  border-radius: 20px;
}

/* 信息卡片 */
.info-cards {
  margin-top: 20px;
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

.teacher-info {
  display: flex;
  align-items: center;
  gap: 12px;
}

.teacher-name {
  font-size: 16px;
  font-weight: bold;
  color: #67C23A;
}

.date-value {
  font-size: 14px;
  color: #606266;
  font-weight: 500;
}

.info-value {
  font-size: 14px;
  color: #606266;
}

/* 科目卡片 */
.subjects-card :deep(.el-card__body) {
  min-height: 100px;
}

.subjects-content {
  display: flex;
  flex-wrap: wrap;
  gap: 12px;
  padding: 10px 0;
}

.subject-tag {
  font-size: 14px;
  padding: 8px 16px;
  border-radius: 20px;
  font-weight: 500;
}

.no-data {
  text-align: center;
  padding: 80px 0;
  background: white;
  border-radius: 8px;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .class-info-page {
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

  .class-overview {
    flex-direction: column;
    text-align: center;
  }

  .class-name {
    font-size: 24px;
  }

  .class-meta {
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
