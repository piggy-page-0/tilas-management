package com.example.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.mapper.LostItemMapper;
import com.example.pojo.LostItem;
import com.example.service.LostItemService;
import org.springframework.stereotype.Service;

/**
 * 失物招领 Service 实现类
 */
@Service
public class LostItemServiceImpl extends ServiceImpl<LostItemMapper, LostItem> implements LostItemService {
}
