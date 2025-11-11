package com.example.service.impl;

import com.example.pojo.Class;
import com.example.service.ClassService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

//@Service
public class ClassServiceImplB implements ClassService {
    Class aClass = new Class();
    @Override
    public List<Class> listClass() {
        aClass.setId(1);
        aClass.setName("1");
        aClass.setClassroom("1");
        aClass.setHeadTeacher("1");
        aClass.setStartDate(LocalDate.now());
        aClass.setEndDate(LocalDate.now());
        aClass.setStatu("1");
        aClass.setSubjects("1");
        aClass.setCreatedTime(LocalDateTime.now());
        aClass.setUpdatedTime(LocalDateTime.now());
        List<Class> list = new ArrayList<>();
        list.add(aClass);
        return list;
    }
    
    @Override
    public boolean add(Class clazz) {
        return false;
    }
    
    @Override
    public Integer delete(List<Integer> ids) {
        return 0;
    }
    
    @Override
    public Class getClassById(Integer id) {
        return null;
    }
    
    @Override
    public boolean update(Class clazz) {
        return false;
    }
}
