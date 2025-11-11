package com.example.controller;

import com.example.mapper.ClassMapper;
import com.example.mapper.CollegeMapper;
import com.example.mapper.StudentMapper;
import com.example.mapper.TeacherMapper;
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
    private TeacherMapper  teacherMapper;
    
    @Autowired
    private ClassMapper classMapper;
    
    @Autowired
    private StudentMapper studentMapper;
    
    @Autowired
    private CollegeMapper collegeMapper;
    
    //获取学院数量
    @GetMapping("/collegeCount")
    public Result<Integer> getCollegeCount(){
        return Result.success(collegeMapper.getCollegeCount());
    }
    
    //获取班级数量
    @GetMapping("/classCount")
    public Result<Integer> getClassCount(){
        return Result.success(classMapper.getClassCount());
    }
    
    //获取教师数量
    @GetMapping("/teacherCount")
    public Result<Integer> getTeacherCount(){
        return Result.success(teacherMapper.getTeacherCount());
    }
    
    //获取学生数量
    @GetMapping("/studentCount")
    public Result<Integer> getStudentCount(){
        return Result.success(studentMapper.getStudentCount());
    }
}
