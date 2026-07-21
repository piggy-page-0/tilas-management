package com.example.controller;

import com.example.pojo.Result;
import com.example.pojo.Student;
import com.example.pojo.StudentLoginDTO;
import com.example.service.StudentService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.utils.JwtUtils;
import java.util.HashMap;

/**
 * 学生登录控制器
 */
@RestController
public class StudentLoginController {

    private static final Logger log = LoggerFactory.getLogger(StudentLoginController.class);

    @Autowired
    private StudentService studentService;

    /**
     * 学生登录
     * POST /login/student
     */
    @PostMapping("/login/student")
    public Result studentLogin(@RequestBody StudentLoginDTO loginDTO) {
        log.info("学生登录: {}", loginDTO);

        // 根据学号查询学生
        LambdaQueryWrapper<Student> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Student::getNo, loginDTO.getNo());
        Student student = studentService.getOne(wrapper);

        if (student == null) {
            return Result.error("学号不存在");
        }

        // 校验密码
        if (!student.getPassword().equals(loginDTO.getPassword())) {
            return Result.error("密码错误");
        }

        // 生成JWT token
        String token = JwtUtils.generateToken(student.getId(), student.getNo());

        // 构建返回数据(不包含密码)
        HashMap<String, Object> data = new HashMap<>();
        data.put("id", student.getId());
        data.put("name", student.getName());
        data.put("no", student.getNo());
        data.put("gender", student.getGender());
        data.put("phone", student.getPhone());
        data.put("clazzId", student.getClazzId());
        data.put("token", token);

        log.info("学生登录成功: {}", student.getNo());
        return Result.success(data);
    }
}
