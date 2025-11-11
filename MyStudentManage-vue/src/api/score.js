import request from "@/utils/request";//引入request.js

/**
 * 教师端成绩管理相关API
 * 包含成绩的增删改查功能
 */

// 分页查询成绩列表
export const selectScorePageApi = (studentId, studentName, className, beginDate, endDate, pageNum, pageSize) => {
    // 构建查询参数对象
    const params = {}
    if (studentId) params.studentId = studentId
    if (studentName) params.studentName = studentName
    if (className) params.className = className
    if (beginDate) params.beginDate = beginDate
    if (endDate) params.endDate = endDate
    params.pageNum = pageNum || 1
    params.pageSize = pageSize || 10

    return request.get('/score', { params })
}

// 添加成绩
export const addScoreApi = (data) => {
    return request.post('/score', data)
}

// 根据ID查询成绩（数据回显）
export const selectScoreByIdApi = (id) => {
    return request.get(`/score/${id}`)
}

// 修改成绩
export const updateScoreApi = (data) => {
    return request.put('/score', data)
}

// 批量删除成绩
export const deleteScoreByIdsApi = (ids) => {
    return request.delete(`/score?ids=${ids}`)
}