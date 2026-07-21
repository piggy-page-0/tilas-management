package com.example.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.pojo.RepairRequest;
import org.apache.ibatis.annotations.Mapper;

/**
 * 报修申请 Mapper 接口
 */
@Mapper
public interface RepairRequestMapper extends BaseMapper<RepairRequest> {
}
