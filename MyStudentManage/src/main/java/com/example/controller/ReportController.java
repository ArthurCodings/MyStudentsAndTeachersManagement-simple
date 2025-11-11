package com.example.controller;

import com.example.mapper.ClassMapper;
import com.example.mapper.StudentMapper;
import com.example.mapper.TeacherMapper;
import com.example.utils.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

/**
 * 报表统计管理
 */
@RestController
@RequestMapping("/report")
public class ReportController {
    
    @Autowired
    private TeacherMapper teacherMapper;
    
    @Autowired
    private ClassMapper classMapper;
    
    @Autowired
    private StudentMapper studentMapper;
    
    //统计教师职位及人数
    @GetMapping("/teacherPosition")
    public Result<List<Map<String, Object>>> teacherPosition() {
        return Result.success(teacherMapper.countTeacherPosition());
    }
    
    //统计教师性别及人数
    @GetMapping("/teacherGender")
    public Result<List<Map<String, Object>>> teacherGender() {
        return Result.success(teacherMapper.countTeacherGender());
    }
    
    //统计班级及人数
    @GetMapping("/classStudents")
    public Result<List<Map<String, Object>>> classStudents() {
        return Result.success(classMapper.countClassStudents());
    }
    
    //统计学生性别及人数
    @GetMapping("/studentGender")
    public Result<List<Map<String, Object>>> studentGender() {
        return Result.success(studentMapper.countStudentGender());
    }
}