package com.example.pojo;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 学员表
 */
@Data
@TableName("student")
public class Student {

    @TableId(type = IdType.AUTO)
    private Integer id;

    /** 姓名 */
    private String name;

    /** 学号 */
    private String no;

    /** 登录密码 */
    private String password;

    /** 性别: 1-男, 2-女 */
    private Integer gender;

    /** 手机号 */
    private String phone;

    /** 身份证号 */
    private String idCard;

    /** 是否来自于院校: 1-是, 0-否 */
    private Integer isCollege;

    /** 联系地址 */
    private String address;

    /** 最高学历: 1-初中, 2-高中, 3-大专, 4-本科, 5-硕士, 6-博士 */
    private Integer degree;

    /** 毕业时间 */
    private LocalDate graduationDate;

    /** 班级ID */
    private Integer clazzId;

    /** 违纪次数 */
    private Integer violationCount;

    /** 违纪扣分 */
    private Integer violationScore;

    /** 创建时间 */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /** 修改时间 */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}
