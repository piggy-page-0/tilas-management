package com.example.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.pojo.LostItem;
import org.apache.ibatis.annotations.Mapper;

/**
 * 失物招领 Mapper 接口
 */
@Mapper
public interface LostItemMapper extends BaseMapper<LostItem> {
}
