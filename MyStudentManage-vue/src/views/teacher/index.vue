<script setup>
import { ref, onMounted ,watch} from 'vue'
import {selectTeacherPageApi,addTeacherApi,selectTeacherByIdApi,updateTeacherApi,deleteTeacherByIdsApi} from '@/api/teacher'
import {selectAllCollegeApi} from '@/api/college'
import { ElMessage,ElMessageBox } from 'element-plus'

//元数据
const positions = ref([
  { label: '教授', value: '教授' },
  { label: '副教授', value: '副教授' },
  { label: '讲师', value: '讲师' }, 
  { label: '班主任', value: '班主任' },
  { label: '心理辅导员', value: '心理辅导员' },
  { label: '体育老师', value: '体育老师' }
])


// 数据模型
const searchTea = ref({name: '', gender: '', data: [],begin:'',end:''}) // 搜索表单数据模型
const tealist = ref([]) // 教师列表数据模型
const dialogVisible = ref(false)// 控制弹窗
const dialogTitle = ref('新增员工')// 控制弹窗标题
const colleges = ref([])//学院模型绑定
const teacher = ref({username: '',name: '',gender: '',age: '',phone: '',position: '',salary: '',college: '',image: ''})//表单提交的模型绑定
const teacherFromRef = ref()//表单实例，用来处理表单验证以及提交数据
const selectIds = ref([])//复选框选中的数据模型
const token = ref('')
// 分页相关的数据模型
const currentPage = ref(1)// 当前页（并且是默认页码为1）
const pageSize = ref(10)// 每页显示的条数（并且是默认每页显示10条）
const background = ref(true)// 是否显示背景色
const total = ref(10)// 总记录数


//获取token
const getToken = () =>{
  const loginUser = JSON.parse(localStorage.getItem('token'))
  if(loginUser && loginUser.token){
    token.value = loginUser.token
  }
}

//钩子函数
onMounted(() => {
  search()
  //获取所有学院
  getCollege()
  //获取token
  getToken()
})

//获取所有学院
const getCollege = async () => {
  const result = await selectAllCollegeApi()
  if (result.code == 1) {
    colleges.value = result.data
  }else{
    ElMessage.error('当前数据有误！请刷新页面！') //弹出错误提示
  }
}

//每页展示记录数变化时触发的方法
const handleSizeChange = (val) => {
  search()
}
//当前页变化时触发的方法
const handleCurrentChange = (val) => {
  search()
}

// 查询教师列表
const search = async () => {
  const result = await selectTeacherPageApi(searchTea.value.name , searchTea.value.gender, searchTea.value.begin, searchTea.value.end,
                                            currentPage.value, pageSize.value)
  if (result.code == 1) {
    tealist.value = result.data.rows
    total.value = result.data.total
  }else{
    ElMessage.error('当前数据有误！请刷新页面！') //弹出错误提示
  }
}

// 清空搜索表单
const clear = () => {
  searchTea.value = {name: '', gender: '', data: [],begin:'',end:''} // 初始化为空字符串
  search()
}

//watch监听（一个对象的data属性）
watch(() => searchTea.value.data, (newValue, oldValue) => {
 if(newValue.length == 2){
  searchTea.value.begin = newValue[0]
  searchTea.value.end = newValue[1] 
 }else{
  searchTea.value.begin = ''
  searchTea.value.end = '' 
 }
})


//新增教师
const addTea = () => {
  dialogVisible.value = true// 控制弹窗
  dialogTitle.value = '新增教师'// 控制弹窗标题
  teacher.value = {username: '',name: '',gender: '',age: '',phone: '',position: '',salary: '',college: '',image: ''}//表单提交的模型绑定
  //重置表单的校验规则
  if(teacherFromRef.value) {
    teacherFromRef.value.resetFields() //表示如果表单的校验规则存在，就重置表单的校验规则
  }
}

//文件上传 图片上传成功后触发
const handleAvatarSuccess = (response) => {
  teacher.value.image = response.data
}
// 文件上传之前触发
const beforeAvatarUpload = (rawFile) => {
  if (rawFile.type !== 'image/jpeg' && rawFile.type !== 'image/png') {
    ElMessage.error('只支持上传图片')
    return false
  } else if (rawFile.size / 1024 / 1024 > 100) {
    ElMessage.error('只能上传100M以内图片')
    return false
  }
  return true
}

// 保存员工
const save = async () => {
  //校验表单
  if(!teacherFromRef.value) return //如果没有数据，就返回
  //validate() 为表单验证的方法，参数为一个回调函数，回调函数的参数为一个布尔值，true表示验证通过，false表示验证失败
  await teacherFromRef.value.validate(async (valid) => {
    if (!valid) {
      ElMessage.error('表单校验不通过！')
    }else{
      let result 
      if (teacher.value.id) {
       //发现当前的数据中有id，说明是修改
        result = await updateTeacherApi(teacher.value)
      }else{
        //发现当前的数据中没有id，说明是新增
        result = await addTeacherApi(teacher.value)
      }
      if (result.code == 1) {
        ElMessage.success('保存成功！')
        dialogVisible.value = false
        search()
      }else{
        ElMessage.error(result.msg)
      }
    }
  });
}

//表单的校验规则
const rules = ref({
  username: [
    { required: true, message: '请输入用户名', trigger: 'blur' },
    { min: 2, max: 20, message: '长度在 2 到 20 个字符', trigger: 'blur' }
  ],
  name: [
    { required: true, message: '请输入姓名', trigger: 'blur' },
    { min: 2, max: 10, message: '长度在 2 到 10 个字符', trigger: 'blur' }
  ],
  gender: [
    { required: true, message: '请选择性别', trigger: 'change' }
  ],
  phone: [
    { required: true, message: '请输入手机号', trigger: 'blur' },
    { pattern: /^1[3456789]\d{9}$/, message: '手机号格式不正确', trigger: 'blur' }
  ],
})


//编辑员工（通过id查询回显）
const edit = async (id) => {
  const result = await selectTeacherByIdApi(id) 
  if (result.code == 1) {
    dialogVisible.value = true// 控制弹窗
    dialogTitle.value = '编辑教师'// 控制弹窗标题
    teacher.value = result.data   
  }
}

//通过id删除
const deleteById = async (id) => {
  ElMessageBox.confirm('您确定要将该教师的全部信息删除吗？','提示',
    {confirmButtonText: '确认',cancelButtonText: '取消', type: 'warning'}).then(async() => {
      const result = await deleteTeacherByIdApi(id)
      if (result.code == 1) {
        ElMessage.success('删除成功！') //弹出提示
        search()//重新查询  
      } else {
        ElMessage.error(result.msg) //弹出错误提示
      }
    }).catch(() => {
      ElMessage.info('您已经取消了删除操作！') })
}

//复选框选中的数据
const handleSelectionChange = (selection) => {
  selectIds.value = selection.map(item => item.id)//将选中的数据的id存入数组
}
//批量删除
const deleteByIds = async () => {
  if(!selectIds.value || selectIds.value.length === 0) {
    ElMessage.warning('请选择要删除的记录！')
    return
  }
  ElMessageBox.confirm('您确定要将选中的教师信息删除吗？','提示',
    {confirmButtonText: '确认',cancelButtonText: '取消', type: 'warning'}).then(async() => {
      const result = await deleteTeacherByIdsApi(selectIds.value);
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
  <h1>教师管理</h1>

  <!-- 搜索栏 -->
  <div class="container">
    <el-form :inline="true" :model="searchTea" class="demo-form-inline">
      <el-form-item label="姓名">
        <el-input v-model="searchTea.name" placeholder="请输入教师的姓名" clearable />
      </el-form-item>

      <!-- 一个表单下拉框 -->
      <el-form-item label="性别">
        <el-select v-model="searchTea.gender" placeholder="请选择" clearable>
          <el-option label="男性" value="1" />
          <el-option label="女性" value="0" />
        </el-select>
      </el-form-item>

      <!-- 一个表单日期选择器 -->
      <el-form-item label="开始时间">
        <el-date-picker
        v-model="searchTea.data"
        type="datetimerange"
        range-separator="到"
        start-placeholder="开始日期"
        end-placeholder="结束日期"
        value-format="YYYY-MM-DD HH:mm:ss"/>
      </el-form-item>

      <!-- 一个表单按钮 -->
      <el-form-item>
        <el-button type="primary" @click="search">查询</el-button>
        <el-button type="info" @click="clear">清空</el-button>
      </el-form-item>
    </el-form>
  </div>

  <!-- 功能按钮 -->
  <div class="container">
    <el-button type="primary"  @click="addTea"> + 新增教师</el-button >
    <el-button type="danger"  @click="deleteByIds">批量删除</el-button>
  </div>

  <!-- 表格 -->
  <div class="container">
    <el-table :data="tealist" border style="width: 100%" @selection-change="handleSelectionChange">
      <!-- 复选框 -->
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column prop="name" label="姓名" width="100" align="center" />
      <el-table-column prop="gender" label="性别" width="50" align="center">
        <!-- 插槽 -->
        <template #default="scope" >
          {{ scope.row.gender == 1 ? '男' : '女' }}
        </template>
      </el-table-column>
      <el-table-column prop="image" label="头像" width="180" align="center">
        <!-- 插槽 -->
        <template #default="scope" >
          <el-image 
            :src="'/api/image/'+scope.row.image" 
            :headers="{'token':token}" 
            style="height: 50px" 
          />
        </template>
      </el-table-column>
      <el-table-column prop="age" label="年龄" width="50" align="center"/>
      <el-table-column prop="college" label="所属学院" width="190" align="center"/>
      <el-table-column prop="position" label="职位" width="100" align="center"/>
      <el-table-column prop="salary" label="月薪" width="80" align="center"/>
      <el-table-column prop="phone" label="联系电话" width="150" align="center"/>
      <el-table-column prop="updatedTime" label="最后操作时间" width="200" align="center"/>
      <el-table-column label="操作" width="300" align="center">
        <!-- 插槽 -->
        <template #default="scope" >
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
      :page-sizes="[5,10, 20, 30, 40,50,75]"
      :background="background"
      layout="total, sizes, prev, pager, next, jumper"
      :total="total"
      @size-change="handleSizeChange"
      @current-change="handleCurrentChange"
    />
  </div>

  <!-- 新增/修改员工的对话框 -->
  <el-dialog v-model="dialogVisible" :title="dialogTitle">
      <el-form :model="teacher" :rules="rules" ref="teacherFromRef" label-width="80px">
        <!-- 基本信息 -->
        <!-- el-row和el-col是element-puls提供的layout布局，采用24分栏的格式将大小等分为24份
             el-row代表着其标签里的内容出现在一行，el-col代表着一行里面的每一列；注意大小总和不要超过24等份
             而gutter是用来设置分栏间距；span是用来控制占据的等份空间的大小 -->
        <!-- 第一行 -->
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="用户名" prop="username">
              <el-input v-model="teacher.username" placeholder="请输入员工用户名，2-20个字"></el-input>
            </el-form-item>
          </el-col>
          
          <el-col :span="12">
            <el-form-item label="姓名" prop="name">
              <el-input v-model="teacher.name" placeholder="请输入员工姓名，2-10个字"></el-input>
            </el-form-item>
          </el-col>
        </el-row>

        <!-- 第二行 -->
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="性别" prop="gender">
              <el-select v-model="teacher.gender" placeholder="请选择性别" style="width: 100%;">
                <el-option label="男" value="1"></el-option>
                <el-option label="女" value="0"></el-option>
              </el-select>
            </el-form-item>
          </el-col>

          <el-col :span="12">
            <el-form-item label="手机号" prop="phone">
              <el-input v-model="teacher.phone" placeholder="请输入员工手机号"></el-input>
            </el-form-item>
          </el-col>
        </el-row>

        <!-- 第三行 -->
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="职位" >
              <el-select v-model="teacher.position" placeholder="请选择职位" style="width: 100%;">
                <el-option v-for="p in positions" :key="p.value" :label="p.name" :value="p.value"></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="薪资" >
              <el-input v-model="teacher.salary" placeholder="请输入教师薪资"></el-input>
            </el-form-item>
          </el-col>
        </el-row>

        <!-- 第四行 -->
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="所属学院" >
              <el-select v-model="teacher.college" placeholder="请选择职位" style="width: 100%;">
                <el-option v-for="p in colleges" :key="p.id" :label="p.name" :value="p.name"></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="年龄" >
              <el-input v-model="teacher.age" placeholder="请输入您的年龄"></el-input>
            </el-form-item>
          </el-col>
        </el-row>

        <!-- 第五行 -->
        <el-row :gutter="20">
          <el-col :span="24">
            <el-form-item label="头像">
              <el-upload
                class="avatar-uploader"
                action="/api/upload"
                :headers="{'token':token}"
                :show-file-list="false"
                :on-success="handleAvatarSuccess"
                :before-upload="beforeAvatarUpload"
                >
                <img v-if="teacher.image" :src="'/api/image/'+teacher.image" class="avatar" />
                <el-icon v-else class="avatar-uploader-icon"><Plus /></el-icon>
              </el-upload>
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

.avatar {
  height: 40px;
}
.avatar-uploader .avatar {
  width: 78px;
  height: 78px;
  display: block;
}
.avatar-uploader .el-upload {
  border: 1px dashed var(--el-border-color);
  border-radius: 6px;
  cursor: pointer;
  position: relative;
  overflow: hidden;
  transition: var(--el-transition-duration-fast);
}

.avatar-uploader .el-upload:hover {
  border-color: var(--el-color-primary);
}

.el-icon.avatar-uploader-icon {
  font-size: 28px;
  color: #8c939d;
  width: 78px;
  height: 78px;
  text-align: center;
  /* 添加灰色的虚线边框 */
  border: 1px dashed var(--el-border-color);
}
</style>