package com.example.service.impl;

import com.example.mapper.ClassMapper;
import com.example.mapper.StudentMapper;
import com.example.pojo.Class;
import com.example.service.ClassService;
import com.example.utils.PageResult;
import com.example.utils.param.ClassQueryParam;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ClassServiceImpl implements ClassService {
    @Autowired
    private ClassMapper classMapper;
    
    @Autowired
    private StudentMapper studentMapper;
    
    @Override
    public List<Class> listClass() {
        return classMapper.list();
    }
    
    @Override
    public boolean add(Class clazz) {
        //检查班级名称是否已存在
        if (classMapper.getClassIdByExactName(clazz.getName()) != null) {
            return false;
        }
        clazz.setCreatedTime(LocalDateTime.now());
        clazz.setUpdatedTime(LocalDateTime.now());
        return classMapper.add(clazz) > 0;
    }
    
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Integer delete(List<Integer> ids) {
        //获取要删除的班级信息
        for (Integer id : ids) {
            Class clazz = classMapper.getClassById(id);
            if (clazz != null) {
                //重置该班级下学生的班级信息
                studentMapper.resetStudentClass(clazz.getName());
            }
        }
        return classMapper.delete(ids);
    }
    
    @Override
    public Class getClassById(Integer id) {
        return classMapper.getClassById(id);
    }
    
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean update(Class clazz) {
        //检查班级名称是否已存在（排除自身）
        if (classMapper.getClassByName(clazz.getName(), clazz.getId()) != null) {
            return false;
        }
        
        //获取原班级信息
        Class oldClass = classMapper.getClassById(clazz.getId());
        if (oldClass != null && !oldClass.getName().equals(clazz.getName())) {
            //更新该班级下学生的班级信息
            studentMapper.updateStudentClass(oldClass.getName(), clazz.getName());
        }
        clazz.setUpdatedTime(LocalDateTime.now());
        int rows = classMapper.update(clazz);
        return rows > 0;
    }
}