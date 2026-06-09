package com.example.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.pojo.EmpQueryParam;
import com.example.pojo.OperateLog;
import com.example.pojo.PageResult;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface LogMapper extends BaseMapper<OperateLog> {
    @Select("SELECT id, operate_emp_id, operate_time, class_name, method_name,method_params, return_value, cost_time " +
            "FROM operate_log ORDER BY operate_time DESC")
    List<OperateLog> page();

}
