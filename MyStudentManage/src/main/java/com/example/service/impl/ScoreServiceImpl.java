package com.example.service.impl;

import com.example.mapper.ScoreMapper;
import com.example.pojo.Score;
import com.example.service.ScoreService;
import com.example.utils.PageResult;
import com.example.utils.param.ScoreQueryParam;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * 成绩服务实现类
 * 实现成绩管理相关的业务逻辑
 */
@Service
public class ScoreServiceImpl implements ScoreService {
    
    @Autowired
    private ScoreMapper scoreMapper;
    
    @Override
    public PageResult<Score> page(ScoreQueryParam scoreQueryParam) {
        //1、设置分页参数
        PageHelper.startPage(scoreQueryParam.getPageNum(), scoreQueryParam.getPageSize());
        //2、执行查询操作，PageHelper会自动拦截并处理分页查询
        Page<Score> page = (Page<Score>) scoreMapper.list(scoreQueryParam);
        //3、返回分页结果
        return new PageResult<>(page.getTotal(), page.getResult());
    }
    
    @Override
    public boolean add(Score score) {
        try {
            //检查学号是否存在于学生表中
            Integer studentExists = scoreMapper.checkStudentExists(score.getStudentId());
            if (studentExists == null) {
                return false;
            }
            
            //自动获取学生姓名和班级信息
            Map<String, Object> studentInfo = scoreMapper.getStudentInfoByStudentId(score.getStudentId());
            if (studentInfo != null) {
                score.setStudentName((String) studentInfo.get("name"));
                score.setClassName((String) studentInfo.get("class_name"));
            }
            
            //计算总分和平均分
            calculateScores(score);
            
            //设置创建时间和更新时间
            score.setCreatedTime(LocalDateTime.now());
            score.setUpdatedTime(LocalDateTime.now());
            
            return scoreMapper.add(score) > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public Integer delete(List<Integer> ids) {
        return scoreMapper.delete(ids);
    }
    
    @Override
    public Score getScoreById(Integer id) {
        return scoreMapper.getScoreById(id);
    }
    
    @Override
    public boolean update(Score score) {
        try {
            //检查学号是否存在于学生表中
            Integer studentExists = scoreMapper.checkStudentExists(score.getStudentId());
            if (studentExists == null) {
                return false;
            }
            
            //自动获取学生姓名和班级信息
            Map<String, Object> studentInfo = scoreMapper.getStudentInfoByStudentId(score.getStudentId());
            if (studentInfo != null) {
                score.setStudentName((String) studentInfo.get("name"));
                score.setClassName((String) studentInfo.get("class_name"));
            }
            
            //计算总分和平均分
            calculateScores(score);
            
            //设置更新时间
            score.setUpdatedTime(LocalDateTime.now());
            
            return scoreMapper.update(score) > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public List<Score> getScoresByStudentId(String studentId) {
        return scoreMapper.getScoresByStudentId(studentId);
    }
    
    /**
     * 计算总分和平均分
     * @param score 成绩对象
     */
    private void calculateScores(Score score) {
        BigDecimal total = BigDecimal.ZERO;
        int count = 0;
        
        //累加各科成绩
        if (score.getChinese() != null) {
            total = total.add(score.getChinese());
            count++;
        }
        if (score.getMath() != null) {
            total = total.add(score.getMath());
            count++;
        }
        if (score.getEnglish() != null) {
            total = total.add(score.getEnglish());
            count++;
        }
        if (score.getPhysics() != null) {
            total = total.add(score.getPhysics());
            count++;
        }
        if (score.getChemistry() != null) {
            total = total.add(score.getChemistry());
            count++;
        }
        if (score.getBiology() != null) {
            total = total.add(score.getBiology());
            count++;
        }
        
        //设置总分
        score.setTotalScore(total);
        
        //计算平均分（保留两位小数）
        if (count > 0) {
            BigDecimal average = total.divide(new BigDecimal(count), 2, RoundingMode.HALF_UP);
            score.setAverageScore(average);
        } else {
            score.setAverageScore(BigDecimal.ZERO);
        }
    }
}

