import request from "@/utils/request";//引入request.js

//获取学院数量
export const getCollegeCountApi = () =>{
    return request.get('/index/collegeCount')
}

//获取教师数量
export const getTeacherCountApi = () =>{
    return request.get('/index/teacherCount')
}

//获取学生数量
export const getStudentCountApi = () =>{
    return request.get('/index/studentCount')
}

//获取班级数量
export const getClassCountApi = () =>{
    return request.get('/index/classCount') 
}