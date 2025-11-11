package com.example.service;

import com.example.pojo.College;
import com.example.pojo.LoginInfo;
import com.example.pojo.Teacher;
import com.example.utils.PageResult;
import com.example.utils.param.TeacherQueryParam;

import java.time.LocalDate;
import java.util.List;

public interface TeacherService {
    
    PageResult<Teacher> page(TeacherQueryParam teacherQueryParam);
    boolean add(Teacher teacher);
    
    Integer delete(List<Integer> ids);
    
    Teacher getTeacherById(Integer id);
    
    boolean update(Teacher teacher);
    
    LoginInfo login(Teacher teacher);
}
