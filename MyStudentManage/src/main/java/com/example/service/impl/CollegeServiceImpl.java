package com.example.service.impl;

import com.example.mapper.CollegeMapper;
import com.example.mapper.TeacherMapper;
import com.example.pojo.College;
import com.example.service.CollegeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CollegeServiceImpl implements CollegeService {
    @Autowired
    private CollegeMapper collegeMapper;
    
    @Autowired
    private TeacherMapper teacherMapper;
    
    @Override
    public List<College> listCollege() {
        return collegeMapper.listCollege();//返回查询结果
    }
    
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Integer deleteCollege(Integer id) {
        //获取要删除的学院信息
        College college = collegeMapper.getCollegeById(id);
        if (college != null) {
            //重置该学院下教师的学院信息为null
            teacherMapper.resetTeacherCollege(college.getName());
        }
        return collegeMapper.deleteCollege(id);//返回删除结果
    }
    
    @Override
    public boolean addCollege(College college) {
        //先进性判断college的name属性是否存在
        if (collegeMapper.getCollegeByName(college.getName())!= null) {
            return false;
        }
        //发现不存在然后执行之后的逻辑
        college.setCreatedTime(LocalDateTime.now());//设置创建时间
        college.setUpdatedTime(LocalDateTime.now());//设置更新时间
        return collegeMapper.addCollege(college) != 0;//返回添加结果
    }
    
    @Override
    public College getCollegeById(Integer id) {
        return collegeMapper.getCollegeById(id);
    }
    
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updateCollege(College college) {
        //先进行判断college的name属性是否存在（排除自身）
        if (collegeMapper.getCollegeByNameExcludeSelf(college.getName(), college.getId()) != null) {
            return false;
        }
        
        //获取原学院信息
        College oldCollege = collegeMapper.getCollegeById(college.getId());
        if (oldCollege != null && !oldCollege.getName().equals(college.getName())) {
            //更新该学院下教师的学院信息
            teacherMapper.updateTeacherCollege(oldCollege.getName(), college.getName());
        }
        college.setUpdatedTime(LocalDateTime.now());//设置更新时间
        return collegeMapper.updateCollege(college)!= 0;
    }
}
