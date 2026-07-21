package com.example.pojo;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 失物招领表
 */
@Data
@TableName("lost_item")
public class LostItem {

    @TableId(type = IdType.AUTO)
    private Integer id;

    /** 物品名称 */
    private String name;

    /** 物品分类 */
    private String category;

    /** 物品描述 */
    private String description;

    /** 拾取地点 */
    private String foundLocation;

    /** 拾取日期 */
    private LocalDate foundDate;

    /** 拾取人 */
    private String finderName;

    /** 联系方式 */
    private String finderContact;

    /** 状态: 0-待认领, 1-已认领 */
    private Integer status;

    /** 认领人姓名 */
    private String claimerName;

    /** 认领人学号 */
    private String claimerNo;

    /** 认领时间 */
    private LocalDateTime claimTime;

    /** 创建时间 */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /** 修改时间 */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}
