package com.example.controller;

import com.example.pojo.PageResult;
import com.example.pojo.Result;
import com.example.pojo.Student;
import com.example.pojo.StudentQueryDTO;
import com.example.service.StudentService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {
    private static final Logger log = LoggerFactory.getLogger(StudentController.class);

    @Autowired
    private StudentService studentService;

    @GetMapping
    public Result queryStudents(StudentQueryDTO queryDTO) {
        PageResult<Student> pageResult = studentService.queryStudents(queryDTO);
        return Result.success(pageResult);
    }

    @DeleteMapping("/{ids}")
    public Result deleteStudent(@PathVariable Integer[] ids){
        studentService.deleteByids(ids);
        return Result.success();
    }

    @PostMapping
    public Result save(@RequestBody Student student){
        studentService.saveStu(student);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result selectById(@PathVariable Integer id){
        Student student = studentService.seleteById(id);
        return Result.success(student);
    }

    @PutMapping
    public Result update(@RequestBody Student student){
        studentService.update(student);
        return Result.success();
    }

    @PutMapping("/violation/{id}/{score}")
    public Result violationHandle(@PathVariable Integer id,@PathVariable Integer score){
        studentService.violationHandle(id,score);
        return Result.success();
    }

}
