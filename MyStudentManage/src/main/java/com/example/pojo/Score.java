package com.example.pojo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 学生成绩实体类
 * 用于存储学生的各科成绩信息
 */
@Data
public class Score {
    /**
     * 主键ID
     */
    private Integer id;
    
    /**
     * 学号
     */
    private String studentId;
    
    /**
     * 学生姓名
     */
    private String studentName;
    
    /**
     * 所在班级
     */
    private String className;
    
    /**
     * 语文成绩
     */
    private BigDecimal chinese;
    
    /**
     * 数学成绩
     */
    private BigDecimal math;
    
    /**
     * 英语成绩
     */
    private BigDecimal english;
    
    /**
     * 物理成绩
     */
    private BigDecimal physics;
    
    /**
     * 化学成绩
     */
    private BigDecimal chemistry;
    
    /**
     * 生物成绩
     */
    private BigDecimal biology;
    
    /**
     * 总分
     */
    private BigDecimal totalScore;
    
    /**
     * 平均分
     */
    private BigDecimal averageScore;
    
    /**
     * 考试日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate examDate;
    
    /**
     * 备注
     */
    private String remark;
    
    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdTime;
    
    /**
     * 更新时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updatedTime;
}

