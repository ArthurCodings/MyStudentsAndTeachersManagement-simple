package com.example.mapper;

import com.example.pojo.Teacher;
import com.example.utils.param.TeacherQueryParam;
import org.apache.ibatis.annotations.*;

import java.util.List;
import java.util.Map;

@Mapper
public interface TeacherMapper {
    //根据条件查询教师列表
    public List<Teacher> list(TeacherQueryParam teacherQueryParam);
    
    //新增教师信息
    @Insert("INSERT INTO teacher (name, username, image, gender, age, college, phone, position, salary, created_time, updated_time) " +
            "VALUES ( #{name}, #{username}, #{image}, #{gender}, #{age}, #{college}, #{phone}, #{position}, #{salary}, #{createdTime}, #{updatedTime})")
    Integer add(Teacher teacher);
    
    //根据id批量删除教师信息
    Integer delete(@Param("ids") List<Integer> ids);
    
    //根据id查询教师信息（数据回显）
    @Select("select id, name, username, image, gender, age, college, phone, position, salary, created_time, updated_time from teacher where id=#{id}")
    Teacher getTeacherById(Integer id);
    
    //更新教师信息
    Integer update(Teacher teacher);
    
    
    //校验用户名是否已经存在
    @Select("select id from teacher where username=#{username}")
    Integer getTeacherByUsername(String username);
    
    //校验用户名是否已经存在（排除自身）
    @Select("select id from teacher where username=#{username} and id!=#{id}")
    Integer getTeacherByUsernameExcludeSelf(@Param("username") String username, @Param("id") Integer id);
    
    //校验电话是否已经存在
    @Select("select id from teacher where phone=#{phone}")
    Integer getTeacherByPhone(String phone);
    
    //校验电话是否已经存在（排除自身）
    @Select("select id from teacher where phone=#{phone} and id!=#{id}")
    Integer getTeacherByPhoneExcludeSelf(@Param("phone") String phone, @Param("id") Integer id);
    
    
    //统计教师的职位以及职位对应的人数
    @MapKey("position")
    List<Map<String, Object>> countTeacherPosition();
    
    //根据学院名称更新教师的学院信息
    @Update("update teacher set college=#{newCollegeName} where college=#{oldCollegeName}")
    Integer updateTeacherCollege(@Param("oldCollegeName") String oldCollegeName, @Param("newCollegeName") String newCollegeName);
    
    //重置指定学院教师的学院信息
    @Update("update teacher set college=null where college=#{collegeName}")
    Integer resetTeacherCollege(@Param("collegeName") String collegeName);
    
    @MapKey("name")
    List<Map<String, Object>> countTeacherGender();
    
    
    //校验学院是否存在
    @Select("select id from college where name=#{name}")
    Integer getCollegeByName(String college);
    
    //根据用户名和密码查询教师信息
    @Select("select id,username,name from teacher where username =#{username} and password = #{password}")
    Teacher selectByUsernameAndPassword(Teacher teacher);
    
    //统计教师人数
    @Select("select count(*) from teacher")
    Integer getTeacherCount();
}
