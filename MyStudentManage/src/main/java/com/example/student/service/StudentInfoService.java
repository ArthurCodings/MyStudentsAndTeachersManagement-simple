package com.example.student.service;

import com.example.pojo.Class;
import com.example.pojo.Student;

/**
 * 学生信息服务接口
 * 提供学生查看个人信息和班级信息的功能
 */
public interface StudentInfoService {
    
    /**
     * 根据学生ID获取学生个人信息
     * @param studentId 学生ID
     * @return 学生个人信息
     */
    Student getStudentInfo(Integer studentId);
    
    /**
     * 根据班级名称获取班级信息
     * @param className 班级名称
     * @return 班级信息
     */
    Class getClassInfo(String className);
}
