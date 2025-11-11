package com.example.service.impl;

import com.example.mapper.TeacherMapper;
import com.example.pojo.LoginInfo;
import com.example.pojo.Teacher;
import com.example.service.TeacherService;
import com.example.utils.JwtUtils;
import com.example.utils.PageResult;
import com.example.utils.param.TeacherQueryParam;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class TeacherServiceImpl implements TeacherService {
    
    @Autowired
    private TeacherMapper teacherMapper;
    
    //分页查询教师信息
    @Override
    public PageResult<Teacher> page(TeacherQueryParam teacherQueryParam) {
        //1、设置分页参数
        PageHelper.startPage(teacherQueryParam.getPageNum(), teacherQueryParam.getPageSize());
        //2、执行查询操作，PageHelper会自动拦截并处理分页查询；
        //注意：查询操作必须在PageHelper.startPage()之后执行，而且只会对紧随其后的第一个查询操作生效
        List<Teacher> rows = teacherMapper.list(teacherQueryParam);
        //3、获取分页查询结果
        Page<Teacher> p = (Page<Teacher>) rows;
        //4、封装并返回分页结果
        return new PageResult<>(p.getTotal(), p.getResult());
    }
    
    //添加教师信息
    @Override
    public boolean add(Teacher teacher) {
        //校验手机号以及用户名是否已经存在
        if (teacherMapper.getTeacherByUsername(teacher.getUsername()) != null) {
            return false;
        }
        if (teacherMapper.getTeacherByPhone(teacher.getPhone()) != null) {
            return false;
        }
        teacher.setCreatedTime(LocalDateTime.now());
        teacher.setUpdatedTime(LocalDateTime.now());
        return teacherMapper.add(teacher) != 0;
    }
    
    //删除教师信息
    @Override
    public Integer delete(List<Integer> ids) {
        return teacherMapper.delete(ids);
    }
    
    //查询回显教师数据
    @Override
    public Teacher getTeacherById(Integer id) {
        return teacherMapper.getTeacherById(id);
    }
    
    //修改教师信息
    @Override
    public boolean update(Teacher teacher) {
        //校验手机号以及用户名是否已经存在（排除自身）
        if (teacherMapper.getTeacherByUsernameExcludeSelf(teacher.getUsername(), teacher.getId()) != null) {
            return false;
        }
        if (teacherMapper.getTeacherByPhoneExcludeSelf(teacher.getPhone(), teacher.getId()) != null) {
            return false;
        }
        teacher.setUpdatedTime(LocalDateTime.now());
        return teacherMapper.update(teacher) != 0;
    }
    
    @Override
    public LoginInfo login(Teacher teacher) {
        //1、调用mapper接口，根据用户名查询用户信息
        Teacher t = teacherMapper.selectByUsernameAndPassword(teacher);
        //2、判断用户是否存在
        if (t != null){
            //生成jwt令牌
            Map<String, Object> claims = new HashMap<>();
            claims.put("id", t.getId());//添加自定义属性
            claims.put("username", t.getUsername());//添加自定义属性
    
            String token = JwtUtils.generateToken(claims);//生成令牌
            
            // 返回 LoginInfo 包含 token
            return new LoginInfo(t.getId(),  t.getUsername(), t.getName(), token);
        }
        //3、不存在返回null
        return null;
    }
}
