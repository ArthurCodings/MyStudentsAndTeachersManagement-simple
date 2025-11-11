<template>
  <div class="score-container">
    <!-- 搜索表单 -->
    <el-card class="search-card">
      <el-form :model="searchForm" label-width="80px" inline>
        <el-form-item label="学号">
          <el-input v-model="searchForm.studentId" placeholder="请输入学号" clearable />
        </el-form-item>
        <el-form-item label="姓名">
          <el-input v-model="searchForm.studentName" placeholder="请输入姓名" clearable />
        </el-form-item>
        <el-form-item label="班级">
          <el-input v-model="searchForm.className" placeholder="请输入班级" clearable />
        </el-form-item>
        <el-form-item label="考试日期">
          <el-date-picker
            v-model="searchForm.examDateRange"
            type="daterange"
            range-separator="至"
            start-placeholder="开始日期"
            end-placeholder="结束日期"
            value-format="YYYY-MM-DD"
          />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="searchScores">查询</el-button>
          <el-button @click="resetSearch">重置</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <!-- 操作按钮 -->
    <div class="button-group">
      <el-button type="primary" @click="showAddDialog">新增成绩</el-button>
      <el-button type="danger" @click="batchDelete" :disabled="selectedScores.length === 0">批量删除</el-button>
    </div>

    <!-- 成绩表格 -->
    <el-card class="table-card">
      <el-table
        :data="scoreList"
        v-loading="loading"
        element-loading-text="数据加载中..."
        @selection-change="handleSelectionChange"
        border>

        <el-table-column type="selection" width="55"></el-table-column>
        <el-table-column prop="studentId" label="学号" width="120" align="center"></el-table-column>
        <el-table-column prop="studentName" label="姓名" width="100" align="center"></el-table-column>
        <el-table-column prop="className" label="班级" width="180" align="center"></el-table-column>
        <el-table-column prop="chinese" label="语文" width="80" align="center"></el-table-column>
        <el-table-column prop="math" label="数学" width="80" align="center"></el-table-column>
        <el-table-column prop="english" label="英语" width="80" align="center"></el-table-column>
        <el-table-column prop="physics" label="物理" width="80" align="center"></el-table-column>
        <el-table-column prop="chemistry" label="化学" width="80" align="center"></el-table-column>
        <el-table-column prop="biology" label="生物" width="80" align="center"></el-table-column>
        <el-table-column prop="totalScore" label="总分" width="80" align="center" sortable></el-table-column>
        <el-table-column prop="averageScore" label="平均分" width="80" align="center" sortable></el-table-column>
        <el-table-column prop="examDate" label="考试日期" width="120" align="center"></el-table-column>
        <el-table-column prop="remark" label="备注" min-width="120" align="center"></el-table-column>
        <el-table-column label="操作" width="150" align="center" fixed="right">
          <template #default="scope">
            <el-button size="small" @click="showEditDialog(scope.row)">编辑</el-button>
            <el-button size="small" type="danger" @click="deleteScore(scope.row.id)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>

      <!-- 分页 -->
      <el-pagination
        v-model:current-page="pagination.pageNum"
        v-model:page-size="pagination.pageSize"
        :page-sizes="[10, 20, 50, 100]"
        :total="pagination.total"
        layout="total, sizes, prev, pager, next, jumper"
        @size-change="handleSizeChange"
        @current-change="handleCurrentChange"
        class="pagination"
      />
    </el-card>

    <!-- 新增/编辑成绩对话框 -->
    <el-dialog
      :title="dialogTitle"
      v-model="dialogVisible"
      width="500px"
      @close="handleDialogClose">

      <el-form :model="scoreForm" :rules="scoreRules" ref="scoreFormRef" label-width="80px">
        <el-form-item label="学号" prop="studentId">
          <el-input v-model="scoreForm.studentId" placeholder="请输入学号" />
        </el-form-item>
        <el-form-item label="语文" prop="chinese">
          <el-input-number v-model="scoreForm.chinese" :min="0" :max="100" :precision="2" controls-position="right" style="width: 100%" />
        </el-form-item>
        <el-form-item label="数学" prop="math">
          <el-input-number v-model="scoreForm.math" :min="0" :max="100" :precision="2" controls-position="right" style="width: 100%" />
        </el-form-item>
        <el-form-item label="英语" prop="english">
          <el-input-number v-model="scoreForm.english" :min="0" :max="100" :precision="2" controls-position="right" style="width: 100%" />
        </el-form-item>
        <el-form-item label="物理" prop="physics">
          <el-input-number v-model="scoreForm.physics" :min="0" :max="100" :precision="2" controls-position="right" style="width: 100%" />
        </el-form-item>
        <el-form-item label="化学" prop="chemistry">
          <el-input-number v-model="scoreForm.chemistry" :min="0" :max="100" :precision="2" controls-position="right" style="width: 100%" />
        </el-form-item>
        <el-form-item label="生物" prop="biology">
          <el-input-number v-model="scoreForm.biology" :min="0" :max="100" :precision="2" controls-position="right" style="width: 100%" />
        </el-form-item>
        <el-form-item label="考试日期" prop="examDate">
          <el-date-picker
            v-model="scoreForm.examDate"
            type="date"
            placeholder="请选择考试日期"
            value-format="YYYY-MM-DD"
            style="width: 100%"
          />
        </el-form-item>
        <el-form-item label="备注" prop="remark">
          <el-input v-model="scoreForm.remark" type="textarea" placeholder="请输入备注" />
        </el-form-item>
      </el-form>

      <template #footer>
        <span class="dialog-footer">
          <el-button @click="dialogVisible = false">取消</el-button>
          <el-button type="primary" @click="submitScore">确定</el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import {
  selectScorePageApi,
  addScoreApi,
  updateScoreApi,
  deleteScoreByIdsApi,
  selectScoreByIdApi
} from '@/api/score'

// 搜索表单
const searchForm = reactive({
  studentId: '',
  studentName: '',
  className: '',
  examDateRange: []
})

// 分页参数
const pagination = reactive({
  pageNum: 1,
  pageSize: 10,
  total: 0
})

// 成绩列表
const scoreList = ref([])
// 加载状态
const loading = ref(false)
// 选中的成绩
const selectedScores = ref([])

// 对话框相关
const dialogVisible = ref(false)
const dialogTitle = ref('')
const isEdit = ref(false)

// 成绩表单
const scoreForm = reactive({
  id: null,
  studentId: '',
  chinese: null,
  math: null,
  english: null,
  physics: null,
  chemistry: null,
  biology: null,
  examDate: '',
  remark: ''
})

// 表单验证规则
const scoreRules = {
  studentId: [{ required: true, message: '请输入学号', trigger: 'blur' }],
  examDate: [{ required: true, message: '请选择考试日期', trigger: 'change' }]
}

// 表单引用
const scoreFormRef = ref()

// 获取成绩列表
const getScoreList = async () => {
  try {
    loading.value = true
    let beginDate = ''
    let endDate = ''

    // 处理日期范围参数
    if (searchForm.examDateRange && searchForm.examDateRange.length === 2) {
      beginDate = searchForm.examDateRange[0] || ''
      endDate = searchForm.examDateRange[1] || ''
    }

    const res = await selectScorePageApi(
      searchForm.studentId,
      searchForm.studentName,
      searchForm.className,
      beginDate,
      endDate,
      pagination.pageNum,
      pagination.pageSize
    )

    if (res.code === 1) {
      scoreList.value = res.data.rows
      pagination.total = res.data.total
    } else {
      ElMessage.error(res.msg || '获取成绩列表失败')
    }
  } catch (error) {
    ElMessage.error('获取成绩列表失败：' + error.message)
  } finally {
    loading.value = false
  }
}

// 搜索成绩
const searchScores = () => {
  pagination.pageNum = 1
  getScoreList()
}

// 重置搜索
const resetSearch = () => {
  searchForm.studentId = ''
  searchForm.studentName = ''
  searchForm.className = ''
  searchForm.examDateRange = []
  pagination.pageNum = 1
  getScoreList()
}

// 处理选择变化
const handleSelectionChange = (selection) => {
  selectedScores.value = selection
}

// 处理页面大小变化
const handleSizeChange = (val) => {
  pagination.pageSize = val
  pagination.pageNum = 1
  getScoreList()
}

// 处理当前页变化
const handleCurrentChange = (val) => {
  pagination.pageNum = val
  getScoreList()
}

// 显示新增对话框
const showAddDialog = () => {
  dialogTitle.value = '新增成绩'
  isEdit.value = false
  // 重置表单
  Object.assign(scoreForm, {
    id: null,
    studentId: '',
    chinese: null,
    math: null,
    english: null,
    physics: null,
    chemistry: null,
    biology: null,
    examDate: '',
    remark: ''
  })
  dialogVisible.value = true
}

// 显示编辑对话框
const showEditDialog = async (row) => {
  dialogTitle.value = '编辑成绩'
  isEdit.value = true
  // 获取成绩详情
  try {
    const res = await selectScoreByIdApi(row.id)
    if (res.code === 1) {
      Object.assign(scoreForm, res.data)
      dialogVisible.value = true
    } else {
      ElMessage.error(res.msg || '获取成绩详情失败')
    }
  } catch (error) {
    ElMessage.error('获取成绩详情失败：' + error.message)
  }
}

// 提交成绩
const submitScore = () => {
  scoreFormRef.value.validate(async (valid) => {
    if (valid) {
      try {
        let res
        if (isEdit.value) {
          // 编辑成绩
          res = await updateScoreApi(scoreForm)
        } else {
          // 新增成绩
          res = await addScoreApi(scoreForm)
        }

        if (res.code === 1) {
          ElMessage.success(`${isEdit.value ? '编辑' : '新增'}成绩成功`)
          dialogVisible.value = false
          getScoreList() // 刷新列表
        } else {
          ElMessage.error(res.msg || `${isEdit.value ? '编辑' : '新增'}成绩失败`)
        }
      } catch (error) {
        ElMessage.error(`${isEdit.value ? '编辑' : '新增'}成绩失败：` + error.message)
      }
    }
  })
}

// 关闭对话框
const handleDialogClose = () => {
  scoreFormRef.value.resetFields()
}

// 删除成绩
const deleteScore = (id) => {
  ElMessageBox.confirm('确定要删除该成绩记录吗？', '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(async () => {
    try {
      const res = await deleteScoreByIdsApi(id)
      if (res.code === 1) {
        ElMessage.success('删除成功')
        getScoreList() // 刷新列表
      } else {
        ElMessage.error(res.msg || '删除失败')
      }
    } catch (error) {
      ElMessage.error('删除失败：' + error.message)
    }
  }).catch(() => {
    ElMessage.info('已取消删除')
  })
}

// 批量删除成绩
const batchDelete = () => {
  if (selectedScores.value.length === 0) {
    ElMessage.warning('请先选择要删除的成绩记录')
    return
  }

  ElMessageBox.confirm(`确定要删除选中的${selectedScores.value.length}条成绩记录吗？`, '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(async () => {
    try {
      const ids = selectedScores.value.map(item => item.id).join(',')
      const res = await deleteScoreByIdsApi(ids)
      if (res.code === 1) {
        ElMessage.success('批量删除成功')
        getScoreList() // 刷新列表
      } else {
        ElMessage.error(res.msg || '批量删除失败')
      }
    } catch (error) {
      ElMessage.error('批量删除失败：' + error.message)
    }
  }).catch(() => {
    ElMessage.info('已取消删除')
  })
}

// 页面加载时获取成绩列表
onMounted(() => {
  getScoreList()
})
</script>

<style scoped>
.score-container {
  padding: 20px;
}

.search-card {
  margin-bottom: 20px;
}

.button-group {
  margin-bottom: 20px;
}

.table-card {
  min-height: 500px;
}

.pagination {
  margin-top: 20px;
  display: flex;
  justify-content: center;
}
</style>