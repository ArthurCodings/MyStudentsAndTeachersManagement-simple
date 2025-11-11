import request from "@/utils/request";//引入request.js

//获取班级列表
export const selectAllClassApi = () =>{
    return request.get('/class')
}

//添加班级
export const addClassApi = (data) =>{
    return request.post('/class',data)
}

//查询班级（数据回显）
export const selectClassByIdApi = (id) =>{
    return request.get(`/class/${id}`)//路径参数，反引号使用模板字符串来拼接
}

//修改班级
export const updateClassApi = (data) =>{
    return request.put('/class',data)
}

//删除班级
export const deleteClassByIdApi = (id) =>{
    return request.delete(`/class?ids=${id}`)//查询参数
}