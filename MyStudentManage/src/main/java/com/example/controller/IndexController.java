package com.example.controller;

import com.example.mapper.ClassMapper;
import com.example.mapper.StudentMapper;
import com.example.utils.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.Mapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/index")
public class IndexController {
    
    @Autowired
    private ClassMapper classMapper;
    
    @Autowired
    private StudentMapper studentMapper;
    
    //获取班级数量
    @GetMapping("/classCount")
    public Result<Integer> getClassCount(){
        return Result.success(classMapper.getClassCount());
    }
    
    //获取学生数量
    @GetMapping("/studentCount")
    public Result<Integer> getStudentCount(){
        return Result.success(studentMapper.getStudentCount());
    }
}
