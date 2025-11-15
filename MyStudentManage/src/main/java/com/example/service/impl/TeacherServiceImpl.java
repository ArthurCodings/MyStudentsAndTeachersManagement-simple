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


    @Override
    public Teacher getTeacherById(Integer id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getTeacherById'");
    }
}
