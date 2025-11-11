package com.example.utils.param;

import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

@Data
public class StudentQueryParam {
    private Integer pageNum = 1;//页码
    private Integer pageSize = 10;//每页显示的记录数
    private String name;
    private String studentId;
    private Integer gender;
    private String className;
    
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime begin;
    
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime end;
}