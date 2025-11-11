package com.example.controller;

import com.example.pojo.Class;
import com.example.service.ClassService;
import com.example.utils.PageResult;
import com.example.utils.Result;
import com.example.utils.param.ClassQueryParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/class")
public class ClassController {
    
    @Autowired
    private ClassService classService;
    
    //用于班级的查询
    @GetMapping
    public Result<List<Class>> listClass() {
        List<Class> classList = classService.listClass();
        return Result.success(classList);
    }
    
    //用于班级的添加
    @Transactional(rollbackFor = {Exception.class})
    @PostMapping
    public Result add(@RequestBody Class clazz) {
        return classService.add(clazz) ? Result.success() : Result.error("班级名称已存在！");
    }
    
    //用于班级的批量删除
    @Transactional(rollbackFor = {Exception.class})
    @DeleteMapping()
    public Result delete(@RequestParam List<Integer> ids) {
        Integer i = classService.delete(ids);
        return i >= 1 ? Result.success() : Result.error("删除失败！");
    }
    
    //用于编辑班级信息的查询回显
    @GetMapping("/{id}")
    public Result<Class> getClassById(@PathVariable Integer id) {
        Class clazz = classService.getClassById(id);
        return clazz != null ? Result.success(clazz) : Result.error("该班级不存在");
    }
    
    //用于更新班级信息
    @Transactional(rollbackFor = {Exception.class})
    @PutMapping
    public Result update(@RequestBody Class clazz) {
        return classService.update(clazz) ? Result.success() : Result.error("班级名称已存在！");
    }
}