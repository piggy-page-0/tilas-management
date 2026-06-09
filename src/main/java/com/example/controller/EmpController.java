package com.example.controller;

import com.example.anno.Log;
import com.example.pojo.Emp;
import com.example.pojo.EmpQueryParam;
import com.example.pojo.PageResult;
import com.example.pojo.Result;
import com.example.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Delete;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("emps")
public class EmpController {
    private static final Logger log = LoggerFactory.getLogger(DeptController.class);

    @Autowired
    EmpService empService;

    @GetMapping
    public Result page(EmpQueryParam  param){
        log.info("分页查询，参数：",param);
        PageResult<Emp> pageResult = empService.page(param);
        return Result.success(pageResult);
    }
    @Log
    @PostMapping
    public Result save(@RequestBody Emp emp){
        log.info("保存员工，数据：{}",emp);
        empService.saveEmp(emp);
        return Result.success();
    }

    @Log
    @DeleteMapping
    public Result delete(Integer[] ids){
        log.info("批量删除员工，ids：{}", Arrays.toString(ids));
        empService.delete(ids);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result getInfo(@PathVariable Integer id){
        log.info("查询员工id为：{}",id);
        Emp emp = empService.getInfo(id);
        return Result.success(emp);
    }
    @Log
    @PutMapping
    public Result update(@RequestBody Emp emp){
        log.info("修改员工，数据：{}",emp);
        empService.updateEmp(emp);
        return Result.success();
    }

    @GetMapping("/list")
    public Result list() {
        log.info("查询所有员工信息");
        List<Emp> empList = empService.list();  // 需要在 Service 中实现
        return Result.success(empList);
    }

}
