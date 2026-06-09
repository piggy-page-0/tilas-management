package com.example.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.pojo.Duty;
import com.example.pojo.DutyQueryDTO;
import com.example.pojo.DutyVO;
import com.example.pojo.PageResult;

public interface DutyService extends IService<Duty> {


    PageResult<DutyVO> queryDuties(DutyQueryDTO queryDTO);

    void deleteByIds(Integer[] ids);

    void saveDuty(Duty duty);

    DutyVO selectById(Integer id);

    void update(Duty duty);
}
