<script setup>
import { ref, onMounted, watch } from 'vue'
import { selectStudentPageApi, addStudentApi, selectStudentByIdApi, updateStudentApi, deleteStudentByIdsApi } from '@/api/student'
import { ElMessage, ElMessageBox } from 'element-plus'

/**
 * 学生管理模块
 * 实现学生信息的增删改查功能
 */

// 数据模型
const searchStudent = ref({name: '', studentId: '', gender: '', className: '', data: [], begin: '', end: ''}) // 搜索表单数据模型
const studentList = ref([]) // 学生列表数据模型
const dialogVisible = ref(false) // 控制弹窗
const dialogTitle = ref('新增学生') // 控制弹窗标题
const student = ref({name: '', studentId: '', gender: '', className: '', absenceCount: 0, demeritScore: 0, address: '', phone: ''}) // 表单提交的模型绑定
const studentFormRef = ref() // 表单实例，用来处理表单验证以及提交数据
const selectIds = ref([]) // 复选框选中的数据模型

// 分页相关的数据模型
const currentPage = ref(1) // 当前页（并且是默认页码为1）
const pageSize = ref(10) // 每页显示的条数（并且是默认每页显示10条）
const background = ref(true) // 是否显示背景色
const total = ref(10) // 总记录数

// 钩子函数
onMounted(() => {
  search()
})

// 每页展示记录数变化时触发的方法
const handleSizeChange = (val) => {
  search()
}

// 当前页变化时触发的方法
const handleCurrentChange = (val) => {
  search()
}

/**
 * 查询学生列表
 * 根据搜索条件获取学生数据并更新列表
 */
const search = async () => {
  const result = await selectStudentPageApi(
    searchStudent.value.name,
    searchStudent.value.studentId,
    searchStudent.value.gender,
    searchStudent.value.className,
    searchStudent.value.begin,
    searchStudent.value.end,
    currentPage.value,
    pageSize.value
  )
  if (result.code == 1) {
    studentList.value = result.data.rows
    total.value = result.data.total
  } else {
    ElMessage.error('当前数据有误！请刷新页面！') // 弹出错误提示
  }
}

/**
 * 清空搜索表单
 * 重置所有搜索条件并重新查询
 */
const clear = () => {
  searchStudent.value = {name: '', studentId: '', gender: '', className: '', data: [], begin: '', end: ''} // 初始化为空字符串
  search()
}

// watch监听（一个对象的data属性）
watch(() => searchStudent.value.data, (newValue, oldValue) => {
  if (newValue.length == 2) {
    searchStudent.value.begin = newValue[0]
    searchStudent.value.end = newValue[1]
  } else {
    searchStudent.value.begin = ''
    searchStudent.value.end = ''
  }
})

/**
 * 新增学生
 * 打开新增学生对话框并重置表单
 */
const addStudent = () => {
  dialogVisible.value = true // 控制弹窗
  dialogTitle.value = '新增学生' // 控制弹窗标题
  student.value = {name: '', studentId: '', gender: '', className: '', absenceCount: 0, demeritScore: 0, address: '', phone: ''} // 表单提交的模型绑定
  // 重置表单的校验规则
  if (studentFormRef.value) {
    studentFormRef.value.resetFields() // 表示如果表单的校验规则存在，就重置表单的校验规则
  }
}

/**
 * 保存学生信息
 * 根据是否有id判断是新增还是修改操作
 */
const save = async () => {
  // 校验表单
  if (!studentFormRef.value) return // 如果没有数据，就返回
  // validate() 为表单验证的方法，参数为一个回调函数，回调函数的参数为一个布尔值，true表示验证通过，false表示验证失败
  await studentFormRef.value.validate(async (valid) => {
    if (!valid) {
      ElMessage.error('表单校验不通过！')
    } else {
      let result
      if (student.value.id) {
        // 发现当前的数据中有id，说明是修改
        result = await updateStudentApi(student.value)
      } else {
        // 发现当前的数据中没有id，说明是新增
        result = await addStudentApi(student.value)
      }
      if (result.code == 1) {
        ElMessage.success('保存成功！')
        dialogVisible.value = false
        search()
      } else {
        ElMessage.error(result.msg)
      }
    }
  })
}

// 表单的校验规则
const rules = ref({
  name: [
    { required: true, message: '请输入姓名', trigger: 'blur' },
    { min: 2, max: 10, message: '长度在 2 到 10 个字符', trigger: 'blur' }
  ],
  studentId: [
    { required: true, message: '请输入学生ID', trigger: 'blur' }
  ],
  gender: [
    { required: false, message: '请选择性别', trigger: 'change' }
  ],
  className: [
    { required: false, message: '请输入所属班级', trigger: 'blur' }
  ],
  phone: [
    { required: false, message: '请输入手机号', trigger: 'blur' },
    { pattern: /^1[3456789]\d{9}$/, message: '手机号格式不正确', trigger: 'blur' }
  ],
})

/**
 * 编辑学生
 * 通过id查询学生信息并回显到表单
 */
const edit = async (id) => {
  const result = await selectStudentByIdApi(id)
  if (result.code == 1) {
    dialogVisible.value = true // 控制弹窗
    dialogTitle.value = '编辑学生' // 控制弹窗标题
    student.value = result.data
  }
}

/**
 * 通过id删除学生
 * 删除前进行确认提示
 */
const deleteById = async (id) => {
  ElMessageBox.confirm('您确定要将该学生的全部信息删除吗？', '提示',
    {confirmButtonText: '确认', cancelButtonText: '取消', type: 'warning'}).then(async() => {
      const result = await deleteStudentByIdsApi(id)
      if (result.code == 1) {
        ElMessage.success('删除成功！') // 弹出提示
        search() // 重新查询
      } else {
        ElMessage.error(result.msg) // 弹出错误提示
      }
    }).catch(() => {
      ElMessage.info('您已经取消了删除操作！')
    })
}

/**
 * 复选框选中的数据处理
 * 获取选中行的id数组
 */
const handleSelectionChange = (selection) => {
  selectIds.value = selection.map(item => item.id) // 将选中的数据的id存入数组
}

/**
 * 批量删除学生
 * 删除选中的多条学生记录
 */
const deleteByIds = async () => {
  if (!selectIds.value || selectIds.value.length === 0) {
    ElMessage.warning('请选择要删除的记录！')
    return
  }
  ElMessageBox.confirm('您确定要将选中的学生信息删除吗？', '提示',
    {confirmButtonText: '确认', cancelButtonText: '取消', type: 'warning'}).then(async() => {
      const result = await deleteStudentByIdsApi(selectIds.value)
      if (result.code == 1) {
        ElMessage.success('删除成功！')
        search()
      } else {
        ElMessage.error(result.msg)
      }
    }).catch(() => {
      ElMessage.info('您已取消删除操作！')
    })
}
</script>

<template>
  <h1>学生管理</h1>

  <!-- 搜索栏 -->
  <div class="container">
    <el-form :inline="true" :model="searchStudent" class="demo-form-inline">
      <el-form-item label="姓名">
        <el-input v-model="searchStudent.name" placeholder="请输入学生姓名" clearable />
      </el-form-item>

      <el-form-item label="学生ID">
        <el-input v-model="searchStudent.studentId" placeholder="请输入学生ID" clearable />
      </el-form-item>

      <!-- 性别下拉框 -->
      <el-form-item label="性别">
        <el-select v-model="searchStudent.gender" placeholder="请选择" clearable>
          <el-option label="男性" value="1" />
          <el-option label="女性" value="0" />
        </el-select>
      </el-form-item>

      <!-- 所属班级 -->
      <el-form-item label="所属班级">
        <el-input v-model="searchStudent.className" placeholder="请输入所属班级" clearable />
      </el-form-item>

      <!-- 日期选择器 -->
      <el-form-item label="开始时间">
        <el-date-picker
          v-model="searchStudent.data"
          type="datetimerange"
          range-separator="到"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
          value-format="YYYY-MM-DD HH:mm:ss"/>
      </el-form-item>

      <!-- 查询按钮 -->
      <el-form-item>
        <el-button type="primary" @click="search">查询</el-button>
        <el-button type="info" @click="clear">清空</el-button>
      </el-form-item>
    </el-form>
  </div>

  <!-- 功能按钮 -->
  <div class="container">
    <el-button type="primary" @click="addStudent"> + 新增学生</el-button>
    <el-button type="danger" @click="deleteByIds">批量删除</el-button>
  </div>

  <!-- 表格 -->
  <div class="container">
    <el-table :data="studentList" border style="width: 100%" @selection-change="handleSelectionChange">
      <!-- 复选框 -->
      <el-table-column type="selection" width="55" align="center" />
      <!-- 序号列 -->
      <el-table-column type="index" label="序号" width="70" align="center" />
      <el-table-column prop="name" label="学生姓名" width="100" align="center" />
      <el-table-column prop="studentId" label="学生ID" width="120" align="center" />
      <el-table-column prop="gender" label="性别" width="80" align="center">
        <!-- 插槽 -->
        <template #default="scope">
          {{ scope.row.gender == 1 ? '男' : '女' }}
        </template>
      </el-table-column>
      <el-table-column prop="className" label="所属班级" width="120" align="center" />
      <el-table-column prop="absenceCount" label="旷课次数" width="70" align="center" />
      <el-table-column prop="demeritScore" label="违纪扣分" width="70" align="center" />
      <el-table-column prop="address" label="住址信息" width="180" align="center" />
      <el-table-column prop="phone" label="联系电话" width="150" align="center" />
      <el-table-column prop="updatedTime" label="最后操作时间" width="200" align="center" />
      <el-table-column label="操作" width="200" align="center">
        <!-- 插槽 -->
        <template #default="scope">
          <el-button type="primary" @click="edit(scope.row.id)"><el-icon><Edit /></el-icon>编辑</el-button>
          <el-button type="danger" @click="deleteById(scope.row.id)"><el-icon><DeleteFilled /></el-icon>删除</el-button>
        </template>
      </el-table-column>
    </el-table>
  </div>

  <!-- 分页条 -->
  <div class="container">
    <el-pagination
      v-model:current-page="currentPage"
      v-model:page-size="pageSize"
      :page-sizes="[5, 10, 20, 30, 40, 50, 75]"
      :background="background"
      layout="total, sizes, prev, pager, next, jumper"
      :total="total"
      @size-change="handleSizeChange"
      @current-change="handleCurrentChange"
    />
  </div>

  <!-- 新增/修改学生的对话框 -->
  <el-dialog v-model="dialogVisible" :title="dialogTitle">
    <el-form :model="student" :rules="rules" ref="studentFormRef" label-width="80px">
      <!-- 基本信息 -->
      <!-- 第一行 -->
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="姓名" prop="name">
            <el-input v-model="student.name" placeholder="请输入学生姓名，2-10个字"></el-input>
          </el-form-item>
        </el-col>
        
        <el-col :span="12">
          <el-form-item label="学生ID" prop="studentId">
            <el-input v-model="student.studentId" placeholder="请输入学生ID"></el-input>
          </el-form-item>
        </el-col>
      </el-row>

      <!-- 第二行 -->
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="性别" prop="gender">
            <el-select v-model="student.gender" placeholder="请选择性别" style="width: 100%;">
              <el-option label="男" value="1"></el-option>
              <el-option label="女" value="0"></el-option>
            </el-select>
          </el-form-item>
        </el-col>

        <el-col :span="12">
          <el-form-item label="所属班级" prop="className">
            <el-input v-model="student.className" placeholder="请输入所属班级"></el-input>
          </el-form-item>
        </el-col>
      </el-row>

      <!-- 第三行 -->
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="旷课次数">
            <el-input v-model="student.absenceCount" placeholder="请输入旷课次数" type="number"></el-input>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="违纪扣分">
            <el-input v-model="student.demeritScore" placeholder="请输入违纪扣分" type="number"></el-input>
          </el-form-item>
        </el-col>
      </el-row>

      <!-- 第四行 -->
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="联系电话" prop="phone">
            <el-input v-model="student.phone" placeholder="请输入联系电话"></el-input>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="住址信息">
            <el-input v-model="student.address" placeholder="请输入住址信息"></el-input>
          </el-form-item>
        </el-col>
      </el-row>
    </el-form>
    
    <!-- 底部按钮 -->
    <template #footer>
      <span class="dialog-footer">
        <el-button type="info" @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="save">保存</el-button>
      </span>
    </template>
  </el-dialog>
</template>

<style scoped>
.container {
  /* 上下间距为15，左右为0 */
  margin: 10px 0;
}
</style>