package com.example.student.controller;

import com.example.pojo.Score;
import com.example.service.ScoreService;
import com.example.utils.JwtUtils;
import com.example.utils.Result;
import io.jsonwebtoken.Claims;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;
import java.util.List;

/**
 * 学生成绩控制器（学生端）
 * 处理学生查看自己成绩的HTTP请求
 */
@RestController
@RequestMapping("/student")
public class StudentScoreController {
    
    @Autowired
    private ScoreService scoreService;
    
    /**
     * 获取学生个人成绩列表
     * 通过JWT令牌中的学生ID获取该学生的所有成绩记录
     * @param token JWT令牌
     * @return 成绩列表
     */
    @GetMapping("/scores")
    public Result getStudentScores(@RequestHeader("token") String token) {
        try {
            // 解析JWT令牌获取学生信息
            Claims claims = JwtUtils.parse(token);
            if (claims == null) {
                return Result.error("无效的令牌！");
            }
            
            // 验证是否为学生类型的token
            String type = (String) claims.get("type");
            if (!"student".equals(type)) {
                return Result.error("无效的学生令牌！");
            }
            
            // 获取学号
            String studentId = (String) claims.get("studentId");
            if (studentId == null || studentId.trim().isEmpty()) {
                return Result.error("令牌中缺少学号信息！");
            }
            
            // 查询学生成绩列表
            List<Score> scores = scoreService.getScoresByStudentId(studentId);
            
            // 如果没有成绩记录，返回空列表
            if (scores == null || scores.isEmpty()) {
                return Result.success(Collections.emptyList());
            }
            
            return Result.success(scores);
            
        } catch (Exception e) {
            return Result.error("获取成绩信息失败！");
        }
    }
}

