package com.example.pojo;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 学生报修申请表
 */
@Data
@TableName("repair_request")
public class RepairRequest {

    @TableId(type = IdType.AUTO)
    private Integer id;

    /** 学生ID */
    private Integer studentId;

    /** 学生姓名 */
    private String studentName;

    /** 学号 */
    private String studentNo;

    /** 报修地点 */
    private String location;

    /** 报修类型 */
    private String itemType;

    /** 故障描述 */
    private String description;

    /** 优先级: 1-低, 2-中, 3-高 */
    private Integer priority;

    /** 状态: 0-待处理, 1-处理中, 2-已完成, 3-已取消 */
    private Integer status;

    /** 处理人 */
    private String handlerName;

    /** 处理备注 */
    private String remark;

    /** 完成时间 */
    private LocalDateTime completeTime;

    /** 创建时间 */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /** 修改时间 */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}
