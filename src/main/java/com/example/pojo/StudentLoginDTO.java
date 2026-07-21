package com.example.pojo;

import lombok.Data;

/**
 * 学生登录请求参数
 */
@Data
public class StudentLoginDTO {
    private String no;        // 学号
    private String password;  // 密码
}
