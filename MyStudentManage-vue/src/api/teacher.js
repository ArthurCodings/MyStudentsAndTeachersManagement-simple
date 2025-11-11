import request from "@/utils/request";//引入request.js

//分页查询教师列表
export const selectTeacherPageApi = (name,gender,begin,end,pageNum,pageSize) =>{
    return request.get(`/teacher?name=${name}&gender=${gender}&begin=${begin}&end=${end}&pageNum=${pageNum}&pageSize=${pageSize}`)
}

//添加教师
export const addTeacherApi = (data) =>{
    return request.post('/teacher',data)
}

//查询教师（数据回显）
export const selectTeacherByIdApi = (id) =>{
    return request.get(`/teacher/${id}`)//路径参数，反引号使用模板字符串来拼接
}

//修改教师
export const updateTeacherApi = (data) =>{
    return request.put('/teacher',data)
}

//批量删除教师
export const deleteTeacherByIdsApi = (ids) =>{
    return request.delete(`/teacher?ids=${ids}`)//查询参数
}
