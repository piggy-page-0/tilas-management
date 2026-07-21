package com.example.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.mapper.StudentMapper;
import com.example.pojo.PageResult;
import com.example.pojo.Student;
import com.example.pojo.StudentQueryDTO;
import com.example.service.StudentService;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class StudentServiceImpl extends ServiceImpl<StudentMapper, Student> implements StudentService {
    @Autowired
    private StudentMapper studentMapper;

    @Override
    public PageResult<Student> queryStudents(StudentQueryDTO queryDTO) {
        PageHelper.startPage(queryDTO.getPage(),queryDTO.getPageSize());
        List<Student> students = studentMapper.selectByCondition(queryDTO);
        // 获取分页信息
        Page<Student> page = (Page<Student>) students;

        return new PageResult<>(
                page.getTotal(),
                page.getResult()
        );
    }

    @Override
    public void deleteByids(Integer[] ids) {
        studentMapper.deleteByIds(ids);
    }

    @Override
    public void saveStu(Student student) {
        student.setUpdateTime(LocalDateTime.now());
        studentMapper.insertStu(student);
    }

    @Override
    public Student seleteById(Integer id) {
        Student student = studentMapper.selectById(id);
        return student;
    }

    @Override
    public void update(Student student) {
        student.setUpdateTime(LocalDateTime.now());
        studentMapper.update(student);
    }

    @Override
    public void violationHandle(Integer id, Integer score) {
        studentMapper.updateScoreById(id,score);
    }


}
