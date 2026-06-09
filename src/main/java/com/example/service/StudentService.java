package com.example.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.pojo.PageResult;
import com.example.pojo.Student;
import com.example.pojo.StudentQueryDTO;

import java.util.List;

public interface StudentService extends IService<Student> {
    PageResult<Student> queryStudents(StudentQueryDTO queryDTO);

    void deleteByids(Integer[] ids);

    void saveStu(Student student);

    Student seleteById(Integer id);

    void update(Student student);

    void violationHandle(Integer id, Integer score);
}
