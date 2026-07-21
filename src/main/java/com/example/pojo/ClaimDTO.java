package com.example.pojo;

import lombok.Data;

/**
 * 认领失物请求参数
 */
@Data
public class ClaimDTO {
    private String claimerName;  // 认领人姓名
    private String claimerNo;    // 认领人学号
}
