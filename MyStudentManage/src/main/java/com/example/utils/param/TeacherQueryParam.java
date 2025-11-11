package com.example.utils.param;

import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 教师查询参数封装类
 * 用于接收前端传递的查询参数
 * 包含分页信息、教师姓名、性别、入职日期范围等
 *
 * @author 123
 */
@Data
public class TeacherQueryParam {
    private Integer pageNum = 1;//页码
    private Integer pageSize = 10;//每页显示的记录数
    private String name;// 教师姓名
    private Integer gender;// 性别
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime begin;// 日期范围
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime end;// 日期范围
}
