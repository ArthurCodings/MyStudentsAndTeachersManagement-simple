package com.example.controller;

import com.example.pojo.College;
import com.example.service.CollegeService;
import com.example.utils.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Slf4j
@RequestMapping("/college")//配置公共路径
@RestController
public class CollegeController {
    
    
    @Autowired
    private CollegeService collegeService;
    
    //用于查询所有学院
    @GetMapping
    public Result<List<College>> listCollege(){
        List<College> collegesList = collegeService.listCollege();
        return Result.success(collegesList);//返回查询结果
    }
    
    //用于删除学院
    @Transactional(rollbackFor = {Exception.class})//添加事务注解，当发生任何异常时，会回滚事务
    @DeleteMapping//采用param请求队列的方式，删除时需要传入id
    public Result deleteCollege(Integer id){
        if (id == null) {
            return Result.error("ID不能为空");
        }
        Integer i = collegeService.deleteCollege(id);
        return i != 0 ? Result.success() : Result.error("删除失败，该学院可能不存在");//返回删除结果
    }
    
    //用于添加学院
    @PostMapping//采用请求body的方式，添加时需要传入College对象
    public Result addCollege(@RequestBody College college){//@RequestBody注解用于将请求体中的JSON数据绑定到College对象上
        return collegeService.addCollege(college) ? Result.success() : Result.error("添加失败");//返回添加结果
    }
    
    
    //用于编辑数据时的回显操作
    @GetMapping("/{id}")//采用param请求路径的方式，查询时需要传入id
    public Result<College> getCollegeById(@PathVariable Integer id){
        College college = collegeService.getCollegeById(id);
        return college!= null? Result.success(college) : Result.error("该学院不存在");//返回查询结果
    }
    
    //用于修改学院
    @Transactional(rollbackFor = {Exception.class})//添加事务注解，当发生任何异常时，会回滚事务
    @PutMapping//采用请求body的方式，添加时需要传入College对象
    public Result updateCollege(@RequestBody College college){//@RequestBody注解用于将请求体中的JSON数据绑定到College对象上
        return collegeService.updateCollege(college)? Result.success() : Result.error("修改失败");
    }
}
