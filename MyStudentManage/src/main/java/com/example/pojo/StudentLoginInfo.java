package com.example.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 学生登录信息封装类
 * 用于封装学生登录后返回的信息，包括学生基本信息和JWT令牌
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentLoginInfo {
    private Integer id;          // 学生ID
    private String studentId;    // 学号
    private String name;         // 学生姓名
    private String token;        // JWT令牌
}
