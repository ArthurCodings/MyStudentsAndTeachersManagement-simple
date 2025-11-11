package com.example.student.service.impl;

import com.example.mapper.ClassMapper;
import com.example.mapper.StudentMapper;
import com.example.pojo.Class;
import com.example.pojo.Student;
import com.example.student.service.StudentInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 学生信息服务实现类
 * 实现学生查看个人信息和班级信息的功能
 */
@Service
public class StudentInfoServiceImpl implements StudentInfoService {
    
    @Autowired
    private StudentMapper studentMapper;
    
    @Autowired
    private ClassMapper classMapper;
    
    /**
     * 根据学生ID获取学生个人信息
     * @param studentId 学生ID
     * @return 学生个人信息
     */
    @Override
    public Student getStudentInfo(Integer studentId) {
        return studentMapper.getStudentById(studentId);
    }
    
    /**
     * 根据班级名称获取班级信息
     * @param className 班级名称
     * @return 班级信息，如果班级不存在返回null
     */
    @Override
    public Class getClassInfo(String className) {
        if (className == null || className.trim().isEmpty()) {
            return null;
        }
        
        // 根据班级名称获取班级ID
        Integer classId = classMapper.getClassIdByExactName(className);
        if (classId != null) {
            // 根据班级ID获取班级详细信息
            return classMapper.getClassById(classId);
        }
        
        return null;
    }
}
