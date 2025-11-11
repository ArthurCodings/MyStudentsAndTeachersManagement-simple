package com.example.service;

import com.example.pojo.Student;
import com.example.utils.PageResult;
import com.example.utils.param.StudentQueryParam;

import java.util.List;

public interface StudentService {
    //分页查询学生信息
    PageResult<Student> page(StudentQueryParam studentQueryParam);
    
    //新增学生信息
    boolean add(Student student);
    
    //删除学生信息
    Integer delete(List<Integer> ids);
    
    //根据id查询学生信息
    Student getStudentById(Integer id);
    
    //更新学生信息
    boolean update(Student student);
}