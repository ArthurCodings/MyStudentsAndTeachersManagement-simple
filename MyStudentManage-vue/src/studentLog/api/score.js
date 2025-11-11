import request from "../utils/request";//引入学生端专用request.js

/**
 * 学生成绩相关API
 * 包含学生查看个人成绩等功能
 */

//获取学生个人成绩列表
export const getStudentScoresApi = () => {
    return request.get('/student/scores')
}