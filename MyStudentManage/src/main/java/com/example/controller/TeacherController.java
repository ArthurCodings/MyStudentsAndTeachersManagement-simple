package com.example.controller;

import com.example.pojo.Teacher;
import com.example.service.TeacherService;
import com.example.utils.PageResult;
import com.example.utils.Result;
import com.example.utils.param.TeacherQueryParam;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/teacher")
public class TeacherController {
    
    @Autowired
    private TeacherService teacherService;
    
    //用于教师的分页查询
    @GetMapping
    public Result page(TeacherQueryParam teacherQueryParam) {
        //通过requestParam注解指定默认值，当请求参数中没有指定pageNum或pageSize时，使用默认值1和10
        //DateTimeFormat注解用于指定日期格式，当请求参数中包含日期类型时，会自动将字符串转换为日期类型
        PageResult<Teacher> pageResult = teacherService.page(teacherQueryParam);
        return Result.success(pageResult);
    }
    
    
    //用于教师的添加
    @Transactional(rollbackFor = {Exception.class})//添加事务注解，当发生任何异常时，会回滚事务
    @PostMapping
    public Result add(@RequestBody Teacher teacher) {
        return teacherService.add(teacher) ? Result.success() : Result.error("用户名或电话重复或者学院信息不存在！");
    }
    
    
    //用于教师的批量删除
    @Transactional(rollbackFor = {Exception.class})//添加事务注解，当发生任何异常时，会回滚事务
    @DeleteMapping()
    public Result delete(@RequestParam List<Integer> ids) {
        Integer i = teacherService.delete(ids);
        return i >= 1 ? Result.success() : Result.error("删除失败！");
    }
    
    //用于编辑教师信息的查询回显
    @GetMapping("/{id}")
    public Result<Teacher> getTeacherById(@PathVariable Integer id) {
        Teacher teacher = teacherService.getTeacherById(id);
        return teacher!= null ? Result.success(teacher) : Result.error("该教师不存在");
    }
    
    //用于编辑教师信息的修改
    @Transactional(rollbackFor = {Exception.class})//添加事务注解，当发生任何异常时，会回滚事务
    @PutMapping
    public Result update(@RequestBody Teacher teacher) {
        return teacherService.update(teacher) ? Result.success() : Result.error("用户名或电话重复或者学院信息不存在！");
    }
}
