package com.example.pojo;

import lombok.Data;

/**
 * 分页查询参数
 */
@Data
public class PageQuery {
    private Integer page = 1;        // 当前页码
    private Integer pageSize = 10;   // 每页条数
}
