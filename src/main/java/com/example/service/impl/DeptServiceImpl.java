package com.example.service.impl;

import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.mapper.DeptMapper;
import com.example.pojo.Dept;
import com.example.service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class DeptServiceImpl extends ServiceImpl<DeptMapper, Dept> implements DeptService {

    @Override
    public List<Dept> findAll() {
        return list();
    }

    @Override
    public void deleteById(Integer id) {
        removeById(id);
    }

    @Override
    public void add(Dept dept) {
        dept.setCreateTime(LocalDateTime.now());
        dept.setUpdateTime(LocalDateTime.now());
        save(dept);
    }

    @Override
    public void update(Dept dept) {
        dept.setUpdateTime(LocalDateTime.now());
        lambdaUpdate().eq(Dept::getId, dept.getId())
                .set(StringUtils.isNotBlank(dept.getName()),Dept::getName, dept.getName())
                .set(dept.getCreateTime() != null,Dept::getCreateTime, dept.getCreateTime())
                .set(dept.getUpdateTime() != null,Dept::getUpdateTime, dept.getUpdateTime())
                .update();
    }

    @Override
    public Dept findById(Integer id) {
        return getById(id);
    }
}
