package com.example.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.pojo.ClaimDTO;
import com.example.pojo.LostItem;
import com.example.pojo.Result;
import com.example.service.LostItemService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.concurrent.Executors;

/**
 * 失物招领控制器
 */
@RestController//响应JSON数据
@RequestMapping("/lostItems")//请求路径
public class LostItemController {

    private static final Logger log = LoggerFactory.getLogger(LostItemController.class);

    @Autowired
    private LostItemService lostItemService;
    /**
     * 分页条件查询失物
     * GET /lostItems?name=&category=&status=&page=1&pageSize=10
     */
    @GetMapping
    public Result queryPage(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) Integer status,
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer pageSize) {

        log.info("分页查询失物: name={}, category={}, status={}, page={}, pageSize={}",
                name, category, status, page, pageSize);

        // 构建查询条件
        LambdaQueryWrapper<LostItem> wrapper = new LambdaQueryWrapper<>();
        if (name != null && !name.isEmpty()) {
            wrapper.like(LostItem::getName, name);// 名称模糊查询
        }
        if (category != null && !category.isEmpty()) {
            wrapper.eq(LostItem::getCategory, category);
        }
        if (status != null) {
            wrapper.eq(LostItem::getStatus, status);
        }
        wrapper.orderByDesc(LostItem::getCreateTime);// 按时间倒序

        // 分页查询
        Page<LostItem> pageParam = new Page<>(page, pageSize);
        Page<LostItem> result = lostItemService.page(pageParam, wrapper);

        // 封装分页结果
        HashMap<String, Object> data = new HashMap<>();
        data.put("rows", result.getRecords());
        data.put("total", result.getTotal());

        return Result.success(data);
    }

    /**
     * 根据ID查询失物
     * GET /lostItems/{id}
     */
    @GetMapping("/{id}")
    public Result queryById(@PathVariable Integer id) {
        log.info("查询失物详情: id={}", id);
        LostItem lostItem = lostItemService.getById(id);
        return Result.success(lostItem);
    }

    /**
     * 新增失物
     * POST /lostItems
     */
    @PostMapping
    public Result add(@RequestBody LostItem lostItem) {
        log.info("新增失物: {}", lostItem);
        lostItem.setStatus(0); // 默认待认领
        lostItemService.save(lostItem);//mybatis-plus的save方法
        return Result.success();
    }

    /**
     * 修改失物
     * PUT /lostItems
     */
    @PutMapping
    public Result update(@RequestBody LostItem lostItem) {
        log.info("修改失物: {}", lostItem);
        lostItemService.updateById(lostItem);
        return Result.success();
    }

    /**
     * 删除失物(支持批量)
     * DELETE /lostItems/{ids}
     */
    @DeleteMapping("/{ids}")
    public Result delete(@PathVariable String ids) {
        log.info("删除失物: ids={}", ids);
        String[] idArr = ids.split(",");
        for (String id : idArr) {
            lostItemService.removeById(Integer.parseInt(id));
        }
        return Result.success();
    }

    /**
     * 认领失物
     * PUT /lostItems/claim/{id}
     */
    @PutMapping("/claim/{id}")
    public Result claim(@PathVariable Integer id, @RequestBody ClaimDTO claimDTO) {
        log.info("认领失物: id={}, claimDTO={}", id, claimDTO);

        LostItem lostItem = lostItemService.getById(id);// 查询失物信息
        if (lostItem == null) {
            return Result.error("失物信息不存在");
        }
        if (lostItem.getStatus() == 1) {
            return Result.error("该物品已被认领");
        }

        // 更新认领信息
        lostItem.setStatus(1);
        lostItem.setClaimerName(claimDTO.getClaimerName());
        lostItem.setClaimerNo(claimDTO.getClaimerNo());
        lostItem.setClaimTime(LocalDateTime.now());
        lostItemService.updateById(lostItem);

        return Result.success();
    }
}
