package com.example.utils.param;

import lombok.Data;

/**
 * 成绩查询参数类
 * 用于封装成绩查询的条件参数
 */
@Data
public class ScoreQueryParam {
    /**
     * 当前页码
     */
    private Integer pageNum = 1;
    
    /**
     * 每页显示条数
     */
    private Integer pageSize = 10;
    
    /**
     * 学号（模糊查询）
     */
    private String studentId;
    
    /**
     * 学生姓名（模糊查询）
     */
    private String studentName;
    
    /**
     * 班级名称（精确查询）
     */
    private String className;
    
    /**
     * 考试开始日期
     */
    private String beginDate;
    
    /**
     * 考试结束日期
     */
    private String endDate;
}

