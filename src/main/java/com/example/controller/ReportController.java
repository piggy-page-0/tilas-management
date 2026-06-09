package com.example.controller;


import com.example.pojo.ClazzCountOption;
import com.example.pojo.JobOption;
import com.example.pojo.Result;
import com.example.service.ReportService;
import org.apache.ibatis.annotations.Select;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("report")
public class ReportController {
    private static final Logger log = LoggerFactory.getLogger(DeptController.class);

    @Autowired
    private ReportService reportService;

    @GetMapping("/empJobData")
    private Result getEmpJobData(){
        log.info("统计职位人数");
        JobOption jobOption = reportService.getEmpJobData();
        return Result.success(jobOption);
    }

    @GetMapping("/empGenderData")
    private Result getEmpGenderData(){
        log.info("统计性别人数");
        List<Map<String,Object>> list = reportService.getEmpGenderData();
        return Result.success(list);
    }

    @GetMapping("/studentDegreeData")
    private Result getStudentDegreeData(){
        log.info("统计学历人数");
        List<Map<String,Object>> list = reportService.getStudentDegreeData();
        return Result.success(list);
    }

    @GetMapping("/studentCountData")
    private Result getStudentCountData(){
        log.info("统计班级人数");
        ClazzCountOption clazzCountOption = reportService.getStudentCountData();
        return Result.success(clazzCountOption);
    }


}
