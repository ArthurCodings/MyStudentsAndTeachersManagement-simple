package com.example.service;

import com.example.pojo.Class;
import com.example.utils.PageResult;
import com.example.utils.param.ClassQueryParam;

import java.util.List;

public interface ClassService {
    //查询班级信息列表
    List<Class> listClass();
    
    //新增班级信息
    boolean add(Class clazz);
    
    //删除班级信息
    Integer delete(List<Integer> ids);
    
    //根据id查询班级信息
    Class getClassById(Integer id);
    
    //更新班级信息
    boolean update(Class clazz);
}