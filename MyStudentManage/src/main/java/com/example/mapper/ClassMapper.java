package com.example.mapper;

import com.example.pojo.Class;
import com.example.utils.param.ClassQueryParam;
import org.apache.ibatis.annotations.*;

import java.util.List;
import java.util.Map;

@Mapper
public interface ClassMapper {
    //查询班级列表
    @Select("select id,name,classroom,head_teacher,start_date,end_date,statu,subjects,created_time,updated_time from class order by updated_time desc ")
    List<Class> list();
    
    //新增班级信息
    @Insert("INSERT INTO class (name, classroom, head_teacher, start_date, end_date, statu, subjects, created_time) " +
            "VALUES (#{name}, #{classroom}, #{headTeacher}, #{startDate}, #{endDate}, #{statu}, #{subjects}, #{createdTime})")
    Integer add(Class clazz);
    
    //根据id批量删除班级信息
    Integer delete(@Param("ids") List<Integer> ids);
    
    //根据id查询班级信息（数据回显）
    @Select("select id,name,classroom,head_teacher,start_date,end_date,statu,subjects,created_time,updated_time from class where id=#{id}")
    Class getClassById(Integer id);
    
    //更新班级信息
    Integer update(Class clazz);
    
    //校验班级名称是否已经存在
    @Select("select id from class where name=#{name} and id!=#{id}")
    Integer getClassByName(@Param("name") String name, @Param("id") Integer id);
    
    //通过精确班级名称查找班级ID
    @Select("select id from class where name=#{name}")
    Integer getClassIdByExactName(@Param("name") String name);
    
    //统计班级及其人数
    @MapKey("name")
    List<Map<String, Object>> countClassStudents();
    
    //统计班级数量
    @Select("select count(*) from class")
    Integer getClassCount();
}