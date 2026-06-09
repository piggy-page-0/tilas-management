package com.example.service;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.pojo.Dept;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface DeptService extends IService<Dept> {
    List<Dept> findAll();

    void deleteById(Integer id);

    void add(Dept dept);

    void update(Dept dept);

    Dept findById(Integer id);
}
