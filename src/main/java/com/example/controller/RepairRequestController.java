package com.example.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.pojo.RepairRequest;
import com.example.pojo.Result;
import com.example.service.RepairRequestService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;

/**
 * 报修申请控制器
 */
@RestController
@RequestMapping("/repairs")
public class RepairRequestController {

    private static final Logger log = LoggerFactory.getLogger(RepairRequestController.class);

    @Autowired
    private RepairRequestService repairRequestService;

    /**
     * 分页条件查询报修(管理端)
     * GET /repairs?studentName=&status=&page=1&pageSize=10
     */
    @GetMapping
    public Result queryPage(
            @RequestParam(required = false) String studentName,
            @RequestParam(required = false) Integer status,
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer pageSize) {

        log.info("管理端分页查询报修: studentName={}, status={}, page={}, pageSize={}",
                studentName, status, page, pageSize);

        // 构建查询条件
        LambdaQueryWrapper<RepairRequest> wrapper = new LambdaQueryWrapper<>();
        if (studentName != null && !studentName.isEmpty()) {
            wrapper.like(RepairRequest::getStudentName, studentName);
        }
        if (status != null) {
            wrapper.eq(RepairRequest::getStatus, status);
        }
        wrapper.orderByDesc(RepairRequest::getCreateTime);

        // 分页查询
        Page<RepairRequest> pageParam = new Page<>(page, pageSize);
        Page<RepairRequest> result = repairRequestService.page(pageParam, wrapper);

        // 封装分页结果
        HashMap<String, Object> data = new HashMap<>();
        data.put("rows", result.getRecords());
        data.put("total", result.getTotal());

        return Result.success(data);
    }

    /**
     * 查询学生自己的报修(学生端)
     * GET /repairs/my?studentId=&page=1&pageSize=10
     */
    @GetMapping("/my")
    public Result queryMy(
            @RequestParam Integer studentId,
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer pageSize) {

        log.info("学生端查询报修: studentId={}, page={}, pageSize={}", studentId, page, pageSize);

        // 构建查询条件 - 只查当前学生的
        LambdaQueryWrapper<RepairRequest> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(RepairRequest::getStudentId, studentId);
        wrapper.orderByDesc(RepairRequest::getCreateTime);

        // 分页查询
        Page<RepairRequest> pageParam = new Page<>(page, pageSize);
        Page<RepairRequest> result = repairRequestService.page(pageParam, wrapper);

        // 封装分页结果
        HashMap<String, Object> data = new HashMap<>();
        data.put("rows", result.getRecords());
        data.put("total", result.getTotal());

        return Result.success(data);
    }

    /**
     * 根据ID查询报修
     * GET /repairs/{id}
     */
    @GetMapping("/{id}")
    public Result queryById(@PathVariable Integer id) {
        log.info("查询报修详情: id={}", id);
        RepairRequest repairRequest = repairRequestService.getById(id);
        return Result.success(repairRequest);
    }

    /**
     * 提交报修(学生端)
     * POST /repairs
     */
    @PostMapping
    public Result add(@RequestBody RepairRequest repairRequest) {
        log.info("提交报修: {}", repairRequest);
        repairRequest.setStatus(0); // 默认待处理
        repairRequest.setPriority(repairRequest.getPriority() == null ? 1 : repairRequest.getPriority());
        repairRequestService.save(repairRequest);
        return Result.success();
    }

    /**
     * 更新报修(管理端处理/学生端撤回)
     * PUT /repairs
     */
    @PutMapping
    public Result update(@RequestBody RepairRequest repairRequest) {
        log.info("更新报修: {}", repairRequest);

        // 如果状态改为已完成，记录完成时间
        if (repairRequest.getStatus() != null && repairRequest.getStatus() == 2) {
            repairRequest.setCompleteTime(LocalDateTime.now());
        }

        repairRequestService.updateById(repairRequest);
        return Result.success();
    }

    /**
     * 删除报修(支持批量)
     * DELETE /repairs/{ids}
     */
    @DeleteMapping("/{ids}")
    public Result delete(@PathVariable String ids) {
        log.info("删除报修: ids={}", ids);
        String[] idArr = ids.split(",");
        for (String id : idArr) {
            repairRequestService.removeById(Integer.parseInt(id));
        }
        return Result.success();
    }
}
