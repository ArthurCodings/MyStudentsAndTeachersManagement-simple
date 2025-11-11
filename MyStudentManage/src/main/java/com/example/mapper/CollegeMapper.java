package com.example.mapper;

import com.example.pojo.College;
import org.apache.ibatis.annotations.*;


import java.util.List;


@Mapper
public interface CollegeMapper {
    
    //查询所有学院
    @Select("select id, name, created_time, updated_time from college order by updated_time desc")
    List<College> listCollege();
    
    
    //删除学院
    Integer deleteCollege(Integer id);//根据id删除学院
    
    
    //根据学院名查询
    @Select("select name from college where name=#{name}")
    String getCollegeByName(String name);
    
    //根据学院名查询（排除自身）
    @Select("select name from college where name=#{name} and id!=#{id}")
    String getCollegeByNameExcludeSelf(@Param("name") String name, @Param("id") Integer id);
    //添加学院
    @Insert("insert into college (name, created_time, updated_time) values (#{name}, #{createdTime}, #{updatedTime})")
    Integer addCollege(College college);
    
    
    //根据id查询
    @Select("select id, name, created_time, updated_time from college where id=#{id}")
    College getCollegeById(Integer id);
    
    
    //更新学院
    int updateCollege(College college);
    
    //获取学院总数
    @Select("select count(*) from college")
    Integer getCollegeCount();
}
