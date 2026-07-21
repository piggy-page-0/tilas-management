package com.example.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.mapper.RepairRequestMapper;
import com.example.pojo.RepairRequest;
import com.example.service.RepairRequestService;
import org.springframework.stereotype.Service;

/**
 * 报修申请 Service 实现类
 */
@Service
public class RepairRequestServiceImpl extends ServiceImpl<RepairRequestMapper, RepairRequest> implements RepairRequestService {
}
