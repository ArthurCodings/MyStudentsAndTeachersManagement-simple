package com.example.controller;

import com.example.pojo.Teacher;
import com.example.service.TeacherService;
import com.example.utils.PageResult;
import com.example.utils.Result;
import com.example.utils.param.TeacherQueryParam;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/teacher")
public class TeacherController {
    
    @Autowired
    private TeacherService teacherService;
    
    //用于编辑教师信息的查询回显
    @GetMapping("/{id}")
    public Result<Teacher> getTeacherById(@PathVariable Integer id) {
        Teacher teacher = teacherService.getTeacherById(id);
        return teacher!= null ? Result.success(teacher) : Result.error("该教师不存在");
    }
    
    //用于编辑教师信息的修改
    @Transactional(rollbackFor = {Exception.class})//添加事务注解，当发生任何异常时，会回滚事务
    @PutMapping
    public Result update(@RequestBody Teacher teacher) {
        return teacherService.update(teacher) ? Result.success() : Result.error("用户名或电话重复或者学院信息不存在！");
    }
}
