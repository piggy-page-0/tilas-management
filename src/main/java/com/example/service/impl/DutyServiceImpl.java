package com.example.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.mapper.DutyMapper;
import com.example.pojo.*;
import com.example.service.DutyService;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

@Service
public class DutyServiceImpl extends ServiceImpl<DutyMapper, Duty> implements DutyService {

    @Autowired
    private DutyMapper dutyMapper;

    @Override
    public PageResult<DutyVO> queryDuties(DutyQueryDTO queryDTO) {
        PageHelper.startPage(queryDTO.getPage(), queryDTO.getPageSize());
        List<DutyVO> duties = dutyMapper.selectByCondition(queryDTO);
        Page<DutyVO> page = (Page<DutyVO>) duties;
        return new PageResult<>(page.getTotal(), page.getResult());
    }

    @Override
    public void deleteByIds(Integer[] ids) {
        if (ids == null || ids.length == 0) {
            throw new IllegalArgumentException("删除ID不能为空");
        }
        dutyMapper.deleteByIds(ids);
    }

    @Override
    public void saveDuty(Duty duty) {
        // 自动设置星期几
        if (duty.getDutyDate() != null) {
            DayOfWeek dayOfWeek = duty.getDutyDate().getDayOfWeek();
            duty.setDutyDay(dayOfWeek.getValue()); // 1=星期一, 7=星期日
        }
        dutyMapper.insert(duty);
    }

    @Override
    public DutyVO selectById(Integer id) {
        DutyVO dutyVO = new DutyVO();
        BeanUtils.copyProperties(getById(id),dutyVO);
        return dutyVO;
    }

    @Override
    public void update(Duty duty) {
        // 更新时重新计算星期几
        if (duty.getDutyDate() != null) {
            DayOfWeek dayOfWeek = duty.getDutyDate().getDayOfWeek();
            duty.setDutyDay(dayOfWeek.getValue());
        }
        lambdaUpdate()
                .eq(Duty::getId, duty.getId())
                .set(duty.getDutyDate() != null, Duty::getDutyDate, duty.getDutyDate())
                .set(duty.getStudentId() != null, Duty::getStudentId, duty.getStudentId())
                .set(duty.getDutyDay() != null, Duty::getDutyDay, duty.getDutyDay())
                .set(duty.getClazzId() != null, Duty::getClazzId, duty.getClazzId())
                .set(Duty::getUpdateTime, LocalDateTime.now())
                .update();
    }
}
