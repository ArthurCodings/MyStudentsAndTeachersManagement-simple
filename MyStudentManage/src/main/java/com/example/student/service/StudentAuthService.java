package com.example.student.service;

import com.example.pojo.Student;
import com.example.pojo.StudentLoginInfo;
import com.example.pojo.StudentLoginRequest;

/**
 * 学生认证服务接口
 * 提供学生登录认证相关功能
 */
public interface StudentAuthService {
    
    /**
     * 学生登录
     * @param loginRequest 登录请求，包含姓名和学号
     * @return 登录信息，包含学生基本信息和JWT令牌
     */
    StudentLoginInfo login(StudentLoginRequest loginRequest);
    
    /**
     * 根据学生ID获取学生信息
     * @param studentId 学生ID
     * @return 学生信息
     */
    Student getStudentById(Integer studentId);
}
