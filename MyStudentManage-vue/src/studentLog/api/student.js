import request from "../utils/request";//引入学生端专用request.js

/**
 * 学生端相关API
 * 包含学生登录、个人信息查看、班级信息查看等功能
 */

//学生登录
export const studentLoginApi = (data) => {
    return request.post('/student/login', data)
}

//获取学生个人信息
export const getStudentInfoApi = () => {
    return request.get('/student/info')
}

//获取学生班级信息
export const getStudentClassApi = () => {
    return request.get('/student/class')
}
