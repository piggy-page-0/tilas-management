package com.example.controller;

import com.example.anno.Log;
import com.example.pojo.Dept;
import com.example.pojo.Result;
import com.example.service.DeptService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
public class DeptController {

    private static final Logger log = LoggerFactory.getLogger(DeptController.class);

    @Autowired
    private DeptService deptService;

    @RequestMapping(value = "/depts",method = RequestMethod.GET)
    public Result list(){
        List<Dept> list = deptService.findAll();
        return Result.success(list);
    }
    @Log
    @DeleteMapping("/depts")
    public Result delete(Integer id){
        log.info("删除id为：{}",id);
        deptService.deleteById(id);
        return Result.success();
    }
    @Log
    @PostMapping("/depts")
    public Result add(@RequestBody Dept dept){
        log.info("添加："+ dept.getName());
        deptService.add(dept);
        return Result.success();
    }


    @GetMapping("/depts/{id}")
    public Result getInfo(@PathVariable Integer id){
       log.info("查询id为："+ id);
        Dept dept = deptService.findById(id);
        return Result.success(dept);
    }
    @Log
    @PutMapping("/depts")
    public Result update(@RequestBody Dept dept){
        log.info("修改："+ dept);
        deptService.update(dept);
        return Result.success();
    }

}
