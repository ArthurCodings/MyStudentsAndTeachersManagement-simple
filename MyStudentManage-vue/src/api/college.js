import request from "@/utils/request";//引入request.js

//获取学院列表
export const selectAllCollegeApi = () =>{
    return request.get('/college')
}

//添加学院
export const addCollegeApi = (data) =>{
    return request.post('/college',data)
}

//查询学院（数据回显）
export const selectCollegeByIdApi = (id) =>{
    return request.get(`/college/${id}`)//路径参数，反引号使用模板字符串来拼接
}

//修改学院
export const updateCollegeApi = (data) =>{
    return request.put('/college',data)
}

//删除学院
export const deleteCollegeByIdApi = (id) =>{
    return request.delete(`/college?id=${id}`)//查询参数
}