package com.example.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.pojo.Emp;
import com.example.pojo.LoginInfo;

public interface LoginService extends IService<Emp> {
    LoginInfo login(Emp emp);
}
