package com.example.service;

import com.example.pojo.Score;
import com.example.utils.PageResult;
import com.example.utils.param.ScoreQueryParam;

import java.util.List;

/**
 * 成绩服务接口
 * 定义成绩管理相关的业务方法
 */
public interface ScoreService {
    
    /**
     * 分页查询成绩信息
     * @param scoreQueryParam 查询参数
     * @return 分页结果
     */
    PageResult<Score> page(ScoreQueryParam scoreQueryParam);
    
    /**
     * 新增成绩信息
     * @param score 成绩对象
     * @return 是否成功
     */
    boolean add(Score score);
    
    /**
     * 删除成绩信息
     * @param ids 成绩ID列表
     * @return 删除的记录数
     */
    Integer delete(List<Integer> ids);
    
    /**
     * 根据id查询成绩信息
     * @param id 成绩ID
     * @return 成绩对象
     */
    Score getScoreById(Integer id);
    
    /**
     * 更新成绩信息
     * @param score 成绩对象
     * @return 是否成功
     */
    boolean update(Score score);
    
    /**
     * 根据学号查询该学生的所有成绩记录
     * @param studentId 学号
     * @return 成绩列表
     */
    List<Score> getScoresByStudentId(String studentId);
}

