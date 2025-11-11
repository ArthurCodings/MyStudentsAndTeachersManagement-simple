package com.example.student.service.impl;

import com.example.mapper.StudentMapper;
import com.example.pojo.Student;
import com.example.pojo.StudentLoginInfo;
import com.example.pojo.StudentLoginRequest;
import com.example.student.service.StudentAuthService;
import com.example.utils.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

/**
 * 学生认证服务实现类
 * 实现学生登录认证相关功能
 */
@Service
public class StudentAuthServiceImpl implements StudentAuthService {
    
    @Autowired
    private StudentMapper studentMapper;
    
    /**
     * 学生登录验证
     * 使用姓名和学号进行登录验证，验证成功后生成JWT令牌
     * @param loginRequest 登录请求，包含姓名和学号
     * @return 登录信息，包含学生基本信息和JWT令牌；验证失败返回null
     */
    @Override
    public StudentLoginInfo login(StudentLoginRequest loginRequest) {
        // 1. 根据学号查询学生信息
        Student student = getStudentByStudentId(loginRequest.getStudentId());
        
        // 2. 验证学生是否存在且姓名匹配
        if (student != null && student.getName().equals(loginRequest.getName())) {
            // 3. 生成JWT令牌
            Map<String, Object> claims = new HashMap<>();
            claims.put("id", student.getId());
            claims.put("studentId", student.getStudentId());
            claims.put("name", student.getName());
            claims.put("type", "student"); // 标识为学生类型的token
            
            String token = JwtUtils.generateToken(claims);
            
            // 4. 返回登录信息
            return new StudentLoginInfo(student.getId(), student.getStudentId(), student.getName(), token);
        }
        
        // 5. 验证失败返回null
        return null;
    }
    
    /**
     * 根据学生ID获取学生信息
     * @param studentId 学生ID
     * @return 学生信息
     */
    @Override
    public Student getStudentById(Integer studentId) {
        return studentMapper.getStudentById(studentId);
    }
    
    /**
     * 根据学号查询学生信息
     * 这是一个私有方法，用于根据学号查询学生完整信息
     * @param studentId 学号
     * @return 学生信息
     */
    private Student getStudentByStudentId(String studentId) {
        return studentMapper.findStudentByStudentId(studentId);
    }
}
