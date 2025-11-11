<script setup>
import { ref ,onMounted} from 'vue'//引入ref
import { selectAllCollegeApi ,addCollegeApi,selectCollegeByIdApi,updateCollegeApi,deleteCollegeByIdApi} from '@/api/college'//引入所有的包装请求方法
import { ElMessage ,ElMessageBox} from 'element-plus'//引入提示框

//数据模型
const collegeData = ref([])//表格渲染的数据模型
const dialogFormVisible = ref(false)//控制显示隐藏；false隐藏；true显示
const college = ref({name: ''})//Dialog对话框
const formTitle = ref('')//Dialog对话框标题
const collegeFromRef = ref()//表单实例


//钩子函数
onMounted(() => {
  search()
})

//查询全部学院信息
const search = async() => {
  const result = await selectAllCollegeApi()
  if (result.code == 1) {
    collegeData.value = result.data;
  }
}

//提交数据
const save = async () => {
  //校验表单
  if(!collegeFromRef.value) return //如果没有数据，就返回
  //validate() 为表单验证的方法，参数为一个回调函数，回调函数的参数为一个布尔值，true表示验证通过，false表示验证失败
  await collegeFromRef.value.validate(async (valid) => {
    if (!valid) {
      ElMessage.error('表单校验不通过！')
    }else{
      let result//定义一个变量，用来接收请求的结果，注意let是可以修改的
      if(college.value.id) {//根据当前的表单是否有id来判断是新增还是修改，如果有id就表示修改，没有id就表示新增
        //执行修改的操作
        result = await updateCollegeApi(college.value)
      }else{
        //执行新增的操作
        result = await addCollegeApi(college.value)
      }

      if (result.code == 1) {
        dialogFormVisible.value = false//关闭对话框
        ElMessage.success("操作成功！") //弹出提示
        search()//重新查询
        college.value = {name: ''}//清空数据
      }else{
        ElMessage.error(result.msg) //弹出错误提示
      }
    }
  });
}

//新增
const addCollege = () => {
  dialogFormVisible.value = true//控制对话框显示；false隐藏；true显示
  formTitle.value = '新增学院'//动态的改变对话框的标题，达到复用的效果
  //重置表单的校验规则
  if(collegeFromRef.value) {
    collegeFromRef.value.resetFields() //表示如果表单的校验规则存在，就重置表单的校验规则
  }
}

//编辑（查询回显）
const edit = async (id) => {
  //重置表单的校验规则
  if(collegeFromRef.value) {
    collegeFromRef.value.resetFields() //表示如果表单的校验规则存在，就重置表单的校验规则
  }
  const result = await selectCollegeByIdApi(id)//根据id查询数据  
  if (result.code == 1) {
    college.value = result.data;//将查询到的数据赋值给表单 
    dialogFormVisible.value = true//控制对话框显示；false隐藏；true显示
    formTitle.value = '编辑学院'//动态的改变对话框的标题，达到复用的效果
  }else{
    ElMessage.error('当前数据有误！请刷新页面！') //弹出错误提示
  }
}

//通过id删除
const deletByID = async (id) => {
  //弹出确认框
  ElMessageBox.confirm('删除该学院会将该学院下的老师的学院信息清除，您确定吗？','提示',
    {confirmButtonText: '确认',cancelButtonText: '取消', type: 'warning'}
  ).then(async() => {//点击确定执行的函数
      const result = await deleteCollegeByIdApi(id)//调用删除的方法
        if (result.code == 1) {
          ElMessage.success('删除成功！') //弹出提示
          search()//重新查询
        }else{
          ElMessage.error(result.msg) //弹出错误提示
        }
    }).catch(() => {//点击取消执行的函数
      ElMessage.info('您已经取消了删除操作！')
    })
}


//表单校验
const rules = ref({
  name: [
    { required: true, message: '学院名称是必填项', trigger: 'blur' },//必填
    { min: 2, max: 10, message: '学院名称的长度应该在2-10位之间', trigger: 'blur' },//长度为3到5
  ]
  
})



</script>

<template>
  <h1>学院管理</h1>
  <div class="container">
    <el-button type="primary" @click="addCollege"> + 新增学院</el-button>
  </div>

  <div class="container">
    <!-- 渲染表格 -->
    <el-table :data="collegeData" border style="width: 100%">
      <el-table-column type="index" label="序号" width="100" align="center" />
      <el-table-column prop="name" label="学院名称" width="300" align="center"/>
      <el-table-column prop="updatedTime" label="最后操作时间" width="400" align="center"/>
      <el-table-column label="操作" align="center">
        <!-- 插槽 -->
        <template #default="scope" >
          <el-button type="primary" @click="edit(scope.row.id)" ><el-icon><Edit /></el-icon>编辑</el-button>
          <el-button type="danger" @click="deletByID(scope.row.id)" ><el-icon><DeleteFilled /></el-icon>删除</el-button>
        </template>
      </el-table-column>
    </el-table>
  </div>

  <!-- dialog对话框组件 -->
  <el-dialog v-model="dialogFormVisible" :title="formTitle" width="500">
    <!-- rules为定义的表单校验规则 ，ref为规范的响应式对象-->
    <el-form :model="college" :rules="rules" ref="collegeFromRef"> 
      <!-- prop的意思是：为当前表单绑定规则数组的哪一个规则 -->
      <el-form-item label="学院名称" label-width="80px" prop="name">
        <el-input v-model="college.name" />
      </el-form-item>
    </el-form>
    <template #footer>
      <div class="dialog-footer">
        <el-button @click="dialogFormVisible = false">取消</el-button>
        <el-button type="primary" @click="save">确定</el-button>
      </div>
    </template>
  </el-dialog>
</template>

<style scoped>
.container {
  /* 上下间距为15，左右为0 */
  margin: 15px 0;
}
</style>
