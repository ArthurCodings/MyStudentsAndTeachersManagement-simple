package com.example.mapper;

import com.example.pojo.Student;
import com.example.utils.param.StudentQueryParam;
import org.apache.ibatis.annotations.*;

import java.util.List;
import java.util.Map;

@Mapper
public interface StudentMapper {
    //根据条件查询学生列表
    List<Student> list(StudentQueryParam studentQueryParam);
    
    //新增学生信息
    @Insert("INSERT INTO student (name, student_id, gender, phone, address, class_name, absence_count, demerit_score, created_time, updated_time) " +
            "VALUES (#{name}, #{studentId}, #{gender}, #{phone}, #{address}, #{className}, #{absenceCount}, #{demeritScore}, #{createdTime}, #{updatedTime})")
    Integer add(Student student);
    
    //根据id批量删除学生信息
    Integer delete(@Param("ids") List<Integer> ids);
    
    //根据id查询学生信息（数据回显）
    @Select("select * from student where id=#{id}")
    Student getStudentById(Integer id);
    
    //更新学生信息
    Integer update(Student student);
    
    //校验学号是否已经存在
    @Select("select id from student where student_id=#{studentId} and id!=#{id}")
    Integer getStudentByStudentId(@Param("studentId") String studentId, @Param("id") Integer id);
    
    //校验学号是否已经存在（精确匹配）
    @Select("select id from student where student_id=#{studentId}")
    Integer getStudentIdByExactStudentId(@Param("studentId") String studentId);
    
    //校验手机号是否已经存在
    @Select("select id from student where phone=#{phone} and id!=#{id}")
    Integer getStudentByPhone(@Param("phone") String phone, @Param("id") Integer id);
    
    //校验手机号是否已经存在（精确匹配）
    @Select("select id from student where phone=#{phone}")
    Integer getStudentIdByExactPhone(@Param("phone") String phone);
    
    //根据班级名称更新学生的班级信息
    @Update("update student set class_name=#{newClassName} where class_name=#{oldClassName}")
    Integer updateStudentClass(@Param("oldClassName") String oldClassName, @Param("newClassName") String newClassName);
    
    //重置指定班级学生的班级信息
    @Update("update student set class_name=null where class_name=#{className}")
    Integer resetStudentClass(@Param("className") String className);
    
    //统计学生性别及人数
    @MapKey("gender")
    List<Map<String, Object>> countStudentGender();
    
    //统计学生
    @Select("select count(*) from student")
    Integer getStudentCount();
    
    //根据学号查询学生信息（用于学生登录验证）
    @Select("select * from student where student_id=#{studentId}")
    Student findStudentByStudentId(@Param("studentId") String studentId);
}