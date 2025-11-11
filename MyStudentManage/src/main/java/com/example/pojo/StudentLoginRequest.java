package com.example.pojo;

import lombok.Data;

/**
 * 学生登录请求类
 * 用于接收学生登录时的姓名和学号信息
 */
@Data
public class StudentLoginRequest {
    private String name;        // 学生姓名
    private String studentId;   // 学号
}
