package com.example.service;

import com.example.pojo.College;
import com.example.pojo.LoginInfo;
import com.example.pojo.Teacher;
import com.example.utils.PageResult;
import com.example.utils.param.TeacherQueryParam;

import java.time.LocalDate;
import java.util.List;

public interface TeacherService {
    
    Teacher getTeacherById(Integer id);
    
    LoginInfo login(Teacher teacher);
}
