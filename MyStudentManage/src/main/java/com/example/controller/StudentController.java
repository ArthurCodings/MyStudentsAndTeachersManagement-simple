package com.example.controller;

import com.example.pojo.Student;
import com.example.service.StudentService;
import com.example.utils.PageResult;
import com.example.utils.Result;
import com.example.utils.param.StudentQueryParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {
    
    @Autowired
    private StudentService studentService;
    
    //用于学生的分页查询
    @GetMapping
    public Result page(StudentQueryParam studentQueryParam) {
        PageResult<Student> pageResult = studentService.page(studentQueryParam);
        return Result.success(pageResult);
    }
    
    //用于学生的添加
    @Transactional(rollbackFor = {Exception.class})
    @PostMapping
    public Result add(@RequestBody Student student) {
        return studentService.add(student) ? Result.success() : Result.error("学号或手机号重复，或者所选班级不存在！");
    }
    
    //用于学生的批量删除
    @Transactional(rollbackFor = {Exception.class})
    @DeleteMapping()
    public Result delete(@RequestParam List<Integer> ids) {
        Integer i = studentService.delete(ids);
        return i >= 1 ? Result.success() : Result.error("删除失败！");
    }
    
    //用于编辑学生信息的查询回显
    @GetMapping("/{id}")
    public Result<Student> getStudentById(@PathVariable Integer id) {
        Student student = studentService.getStudentById(id);
        return student != null ? Result.success(student) : Result.error("该学生不存在");
    }
    
    //用于更新学生信息
    @Transactional(rollbackFor = {Exception.class})
    @PutMapping
    public Result update(@RequestBody Student student) {
        return studentService.update(student) ? Result.success() : Result.error("学号或手机号重复，或者所选班级不存在！");
    }
}