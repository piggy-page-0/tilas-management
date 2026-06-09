package com.example.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.pojo.EmpQueryParam;
import com.example.pojo.OperateLog;
import com.example.pojo.PageResult;

public interface LogService extends IService<OperateLog> {
    PageResult<OperateLog> page(Integer page,Integer pageSize);
}
