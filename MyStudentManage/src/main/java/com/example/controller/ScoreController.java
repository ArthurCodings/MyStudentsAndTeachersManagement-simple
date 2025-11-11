package com.example.controller;

import com.example.pojo.Score;
import com.example.service.ScoreService;
import com.example.utils.PageResult;
import com.example.utils.Result;
import com.example.utils.param.ScoreQueryParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 成绩管理控制器（教师端）
 * 处理教师对学生成绩的增删改查操作
 */
@RestController
@RequestMapping("/score")
public class ScoreController {
    
    @Autowired
    private ScoreService scoreService;
    
    /**
     * 分页查询成绩信息
     * @param scoreQueryParam 查询参数
     * @return 分页结果
     */
    @GetMapping
    public Result page(ScoreQueryParam scoreQueryParam) {
        PageResult<Score> pageResult = scoreService.page(scoreQueryParam);
        return Result.success(pageResult);
    }
    
    /**
     * 新增成绩信息
     * @param score 成绩对象
     * @return 操作结果
     */
    @Transactional(rollbackFor = {Exception.class})
    @PostMapping
    public Result add(@RequestBody Score score) {
        return scoreService.add(score) ? Result.success() : Result.error("学号不存在，请先添加学生信息！");
    }
    
    /**
     * 批量删除成绩信息
     * @param ids 成绩ID列表
     * @return 操作结果
     */
    @Transactional(rollbackFor = {Exception.class})
    @DeleteMapping()
    public Result delete(@RequestParam List<Integer> ids) {
        Integer i = scoreService.delete(ids);
        return i >= 1 ? Result.success() : Result.error("删除失败！");
    }
    
    /**
     * 根据id查询成绩信息（用于编辑回显）
     * @param id 成绩ID
     * @return 成绩对象
     */
    @GetMapping("/{id}")
    public Result<Score> getScoreById(@PathVariable Integer id) {
        Score score = scoreService.getScoreById(id);
        return score != null ? Result.success(score) : Result.error("该成绩记录不存在");
    }
    
    /**
     * 更新成绩信息
     * @param score 成绩对象
     * @return 操作结果
     */
    @Transactional(rollbackFor = {Exception.class})
    @PutMapping
    public Result update(@RequestBody Score score) {
        return scoreService.update(score) ? Result.success() : Result.error("学号不存在，请检查学生信息！");
    }
}

