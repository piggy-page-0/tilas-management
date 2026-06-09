package com.example.controller;

import com.example.pojo.*;
import com.example.service.ClazzService;
import com.example.service.EmpService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("clazzs")
@RestController
public class ClazzController {

    private static final Logger log = LoggerFactory.getLogger(DeptController.class);
    @Autowired
    private ClazzService clazzService;

    @GetMapping
    private Result page(ClazzQueryParam  param){
        log.info("分页查询，参数：",param);
        PageResult<Clazz> pageResult = clazzService.page(param);
        return Result.success(pageResult);

    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Integer id){
        clazzService.delete(id);
        return Result.success();
    }

    @PostMapping
    public Result save(@RequestBody Clazz clazz){
        log.info("保存班级信息：{}",clazz);
        clazzService.saveClazz(clazz);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result getInfo(@PathVariable Integer id){
        log.info("查询班级id为：{}",id);
        Clazz clazz = clazzService.getInfo(id);
        return Result.success(clazz);
    }

    @PutMapping
    public Result update(@RequestBody Clazz clazz){
        log.info("修改班级信息：{}",clazz);
        clazzService.update(clazz);
        return Result.success();
    }

    @GetMapping("/list")
    public Result findAll(){
        log.info("查询所有班级信息");
        List<Clazz> clazzList = clazzService.findAll();
        return Result.success(clazzList);
    }



}
