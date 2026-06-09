package com.example.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.mapper.EmpMapper;
import com.example.pojo.Emp;
import com.example.pojo.LoginInfo;
import com.example.service.LoginService;
import com.example.utils.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class LoginServiceImpl extends ServiceImpl<EmpMapper, Emp> implements LoginService {
    @Autowired
    EmpMapper empMapper;

    @Override
    public LoginInfo login(Emp emp) {
        Emp e = empMapper.selectUsernamePassword(emp);
        if(e != null){
            Map<String,Object> claims = new HashMap<>();
            claims.put("id",e.getId());
            claims.put("username",e.getUsername());
            String token = JwtUtils.generateToken(claims);
            return new LoginInfo(e.getId(),e.getUsername(),e.getName(),token);
        }
        return null;
    }
}
