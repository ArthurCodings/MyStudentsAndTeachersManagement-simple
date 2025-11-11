import request from "@/utils/request";//引入request.js

/**
 * 学生管理相关API
 * 包含分页查询、添加、查询单个、修改、批量删除等功能
 */

//分页查询学生列表
export const selectStudentPageApi = (name, studentId, gender, className, begin, end, pageNum, pageSize) =>{
    return request.get(`/student?name=${name}&studentId=${studentId}&gender=${gender}&className=${className}&begin=${begin}&end=${end}&pageNum=${pageNum}&pageSize=${pageSize}`)
}

//添加学生
export const addStudentApi = (data) =>{
    return request.post('/student', data)
}

//查询学生（数据回显）
export const selectStudentByIdApi = (id) =>{
    return request.get(`/student/${id}`)//路径参数，反引号使用模板字符串来拼接
}

//修改学生
export const updateStudentApi = (data) =>{
    return request.put('/student', data)
}

//批量删除学生
export const deleteStudentByIdsApi = (ids) =>{
    return request.delete(`/student?ids=${ids}`)//查询参数
}