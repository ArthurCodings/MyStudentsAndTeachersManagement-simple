package com.example.student.controller;

import com.example.pojo.StudentLoginInfo;
import com.example.pojo.StudentLoginRequest;
import com.example.student.service.StudentAuthService;
import com.example.utils.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 学生登录控制器
 * 处理学生登录相关的HTTP请求
 */
@RestController
@RequestMapping("/student")
public class StudentLoginController {
    
    @Autowired
    private StudentAuthService studentAuthService;
    
    /**
     * 学生登录接口
     * 接收学生姓名和学号，验证后返回登录信息和JWT令牌
     * @param loginRequest 登录请求，包含姓名和学号
     * @return 登录结果，成功返回学生信息和token，失败返回错误信息
     */
    @PostMapping("/login")
    public Result login(@RequestBody StudentLoginRequest loginRequest) {
        // 参数校验
        if (loginRequest.getName() == null || loginRequest.getName().trim().isEmpty()) {
            return Result.error("学生姓名不能为空！");
        }
        if (loginRequest.getStudentId() == null || loginRequest.getStudentId().trim().isEmpty()) {
            return Result.error("学号不能为空！");
        }
        
        // 调用服务层进行登录验证
        StudentLoginInfo loginInfo = studentAuthService.login(loginRequest);
        
        if (loginInfo != null) {
            return Result.success(loginInfo);
        }
        
        return Result.error("学生姓名或学号错误！");
    }
}
