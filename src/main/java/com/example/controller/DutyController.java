package com.example.controller;

import com.example.pojo.*;
import com.example.service.DutyService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/duties")
public class DutyController {

    private static final Logger log = LoggerFactory.getLogger(DutyController.class);

    @Autowired
    private DutyService dutyService;

    @GetMapping
    public Result queryDuties(DutyQueryDTO queryDTO) {
        PageResult<DutyVO> pageResult = dutyService.queryDuties(queryDTO);
        return Result.success(pageResult);
    }

    @DeleteMapping("/{ids}")
    public Result deleteDuty(@PathVariable Integer[] ids) {
        dutyService.deleteByIds(ids);
        return Result.success();
    }

    @PostMapping
    public Result save(@RequestBody Duty duty) {
        dutyService.saveDuty(duty);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result selectById(@PathVariable Integer id) {
        DutyVO dutyVO = dutyService.selectById(id);
        return Result.success(dutyVO);
    }

    @PutMapping
    public Result update(@RequestBody Duty duty) {
        dutyService.update(duty);
        return Result.success();
    }
}
