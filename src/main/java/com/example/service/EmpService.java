package com.example.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.pojo.Emp;
import com.example.pojo.EmpQueryParam;
import com.example.pojo.PageResult;

import java.time.LocalDate;

public interface EmpService extends IService<Emp> {


    PageResult<Emp> page(EmpQueryParam  param);

    void saveEmp(Emp emp);

    void delete(Integer[] ids);

    Emp getInfo(Integer id);

    void updateEmp(Emp emp);
}
