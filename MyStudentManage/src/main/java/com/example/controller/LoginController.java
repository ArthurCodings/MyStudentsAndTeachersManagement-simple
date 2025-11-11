package com.example.controller;

import com.example.pojo.LoginInfo;
import com.example.pojo.Teacher;
import com.example.service.TeacherService;
import com.example.utils.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

//登录controller
@RestController
public class LoginController {
    @Autowired
    private TeacherService teacherService;
    @PostMapping("/login")
    public Result login(@RequestBody Teacher teacher){
        LoginInfo loginInfo = teacherService.login(teacher);
        if (loginInfo != null){
            return Result.success(loginInfo);
        }
        return Result.error("用户名或密码错误！");
    }
}
