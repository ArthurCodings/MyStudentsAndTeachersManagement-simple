package com.example.service.impl;

import com.example.mapper.ClassMapper;
import com.example.mapper.StudentMapper;
import com.example.pojo.Student;
import com.example.pojo.Class;
import com.example.service.StudentService;
import com.example.utils.PageResult;
import com.example.utils.param.StudentQueryParam;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {
    @Autowired
    private StudentMapper studentMapper;
    
    @Autowired
    private ClassMapper classMapper;
    
    @Override
    public PageResult<Student> page(StudentQueryParam studentQueryParam) {
        //1、设置分页参数
        PageHelper.startPage(studentQueryParam.getPageNum(), studentQueryParam.getPageSize());
        //2、执行查询操作，PageHelper会自动拦截并处理分页查询；
        Page<Student> page = (Page<Student>) studentMapper.list(studentQueryParam);
        //3、返回分页结果
        return new PageResult<>(page.getTotal(), page.getResult());
    }
    
    @Override
    public boolean add(Student student) {
        //检查学号是否已存在（添加时无需排除自身）
        if (studentMapper.getStudentIdByExactStudentId(student.getStudentId()) != null) {
            return false;
        }
        //检查手机号是否已存在（添加时无需排除自身）
        if (studentMapper.getStudentIdByExactPhone(student.getPhone()) != null) {
            return false;
        }
        student.setCreatedTime(LocalDateTime.now());
        student.setUpdatedTime(LocalDateTime.now());
        return studentMapper.add(student) > 0;
    }
    
    @Override
    public Integer delete(List<Integer> ids) {
        return studentMapper.delete(ids);
    }
    
    @Override
    public Student getStudentById(Integer id) {
        return studentMapper.getStudentById(id);
    }
    
    @Override
    public boolean update(Student student) {
        //检查学号是否已存在（排除自身）
        if (studentMapper.getStudentByStudentId(student.getStudentId(), student.getId()) != null) {
            return false;
        }
        //检查手机号是否已存在（排除自身）
        if (studentMapper.getStudentByPhone(student.getPhone(), student.getId()) != null) {
            return false;
        }
        student.setUpdatedTime(LocalDateTime.now());
        return studentMapper.update(student) > 0;
    }
}