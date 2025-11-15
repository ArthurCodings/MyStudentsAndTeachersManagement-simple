import request from '@/utils/request';


// 获取班级学生人数统计数据
export const getClassStudentsApi = () => {
    return request.get('/report/classStudents');
};

// 获取学生性别统计数据
export const getStudentGenderApi = () => {
    return request.get('/report/studentGender');
};