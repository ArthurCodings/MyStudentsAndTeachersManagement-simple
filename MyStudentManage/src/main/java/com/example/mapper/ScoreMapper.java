package com.example.mapper;

import com.example.pojo.Score;
import com.example.utils.param.ScoreQueryParam;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * 成绩数据访问层接口
 * 负责成绩相关的数据库操作
 */
@Mapper
public interface ScoreMapper {
    
    /**
     * 根据条件查询成绩列表（分页）
     * @param scoreQueryParam 查询参数
     * @return 成绩列表
     */
    List<Score> list(ScoreQueryParam scoreQueryParam);
    
    /**
     * 新增成绩信息
     * @param score 成绩对象
     * @return 影响的行数
     */
    Integer add(Score score);
    
    /**
     * 根据id批量删除成绩信息
     * @param ids 成绩ID列表
     * @return 影响的行数
     */
    Integer delete(@Param("ids") List<Integer> ids);
    
    /**
     * 根据id查询成绩信息（数据回显）
     * @param id 成绩ID
     * @return 成绩对象
     */
    @Select("select * from score where id=#{id}")
    Score getScoreById(Integer id);
    
    /**
     * 更新成绩信息
     * @param score 成绩对象
     * @return 影响的行数
     */
    Integer update(Score score);
    
    /**
     * 根据学号查询该学生的成绩记录
     * @param studentId 学号
     * @return 成绩列表
     */
    @Select("select * from score where student_id=#{studentId} order by exam_date desc, updated_time desc")
    List<Score> getScoresByStudentId(@Param("studentId") String studentId);
    
    /**
     * 检查学号是否存在于学生表中
     * @param studentId 学号
     * @return 学生ID，不存在返回null
     */
    @Select("select id from student where student_id=#{studentId}")
    Integer checkStudentExists(@Param("studentId") String studentId);
    
    /**
     * 根据学号获取学生姓名和班级信息
     * @param studentId 学号
     * @return 包含学生信息的Map
     */
    @Select("select name, class_name from student where student_id=#{studentId}")
    java.util.Map<String, Object> getStudentInfoByStudentId(@Param("studentId") String studentId);
}

