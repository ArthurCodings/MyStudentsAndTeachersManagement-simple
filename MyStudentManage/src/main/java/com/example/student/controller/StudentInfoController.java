package com.example.student.controller;

import com.example.pojo.Class;
import com.example.pojo.Student;
import com.example.student.service.StudentInfoService;
import com.example.utils.JwtUtils;
import com.example.utils.Result;
import io.jsonwebtoken.Claims;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 学生信息控制器
 * 处理学生查看个人信息和班级信息的HTTP请求
 */
@RestController
@RequestMapping("/student")
public class StudentInfoController {
    
    @Autowired
    private StudentInfoService studentInfoService;
    
    /**
     * 获取学生个人信息
     * 通过JWT令牌中的学生ID获取学生个人详细信息
     * @param token JWT令牌
     * @return 学生个人信息
     */
    @GetMapping("/info")
    public Result getStudentInfo(@RequestHeader("token") String token) {
        try {
            // 解析JWT令牌获取学生信息
            Claims claims = JwtUtils.parse(token);
            if (claims == null) {
                return Result.error("无效的令牌！");
            }
            
            // 验证是否为学生类型的token
            String type = (String) claims.get("type");
            if (!"student".equals(type)) {
                return Result.error("无效的学生令牌！");
            }
            
            // 获取学生ID
            Integer studentId = (Integer) claims.get("id");
            if (studentId == null) {
                return Result.error("令牌中缺少学生ID！");
            }
            
            // 查询学生信息
            Student student = studentInfoService.getStudentInfo(studentId);
            if (student == null) {
                return Result.error("学生信息不存在！");
            }
            
            return Result.success(student);
            
        } catch (Exception e) {
            return Result.error("获取学生信息失败！");
        }
    }
    
    /**
     * 获取学生所在班级信息
     * 通过JWT令牌获取学生信息，然后根据学生的班级名称查询班级详细信息
     * @param token JWT令牌
     * @return 班级信息
     */
    @GetMapping("/class")
    public Result getStudentClassInfo(@RequestHeader("token") String token) {
        try {
            // 解析JWT令牌获取学生信息
            Claims claims = JwtUtils.parse(token);
            if (claims == null) {
                return Result.error("无效的令牌！");
            }
            
            // 验证是否为学生类型的token
            String type = (String) claims.get("type");
            if (!"student".equals(type)) {
                return Result.error("无效的学生令牌！");
            }
            
            // 获取学生ID
            Integer studentId = (Integer) claims.get("id");
            if (studentId == null) {
                return Result.error("令牌中缺少学生ID！");
            }
            
            // 先获取学生信息，从中获取班级名称
            Student student = studentInfoService.getStudentInfo(studentId);
            if (student == null) {
                return Result.error("学生信息不存在！");
            }
            
            // 如果学生没有分配班级
            if (student.getClassName() == null || student.getClassName().trim().isEmpty()) {
                return Result.error("该学生尚未分配班级！");
            }
            
            // 根据班级名称查询班级信息
            Class classInfo = studentInfoService.getClassInfo(student.getClassName());
            if (classInfo == null) {
                return Result.error("班级信息不存在！");
            }
            
            return Result.success(classInfo);
            
        } catch (Exception e) {
            return Result.error("获取班级信息失败！");
        }
    }
}
