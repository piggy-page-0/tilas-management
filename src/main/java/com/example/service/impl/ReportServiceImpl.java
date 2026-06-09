package com.example.service.impl;

import com.example.mapper.ClazzMapper;
import com.example.mapper.EmpMapper;
import com.example.mapper.StudentMapper;
import com.example.pojo.ClazzCountOption;
import com.example.pojo.JobOption;
import com.example.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class ReportServiceImpl implements ReportService {

    @Autowired
    EmpMapper empMapper;
    @Autowired
    StudentMapper studentMapper;

    @Override
    public JobOption getEmpJobData() {
        List<Map<String,Object>> list = empMapper.countEmpJobData();
        List<Object> jobList = list.stream().map(dataMap -> dataMap.get("pos")).toList();
        List<Object> dataList = list.stream().map(dataMap -> dataMap.get("num")).toList();
        return new JobOption(jobList,dataList);
    }

    @Override
    public List<Map<String, Object>> getEmpGenderData() {
        return empMapper.countEmpGenderData();
    }

    @Override
    public List<Map<String, Object>> getStudentDegreeData() {
        return studentMapper.countStudentDegreeData();

    }

    @Override
    public ClazzCountOption getStudentCountData() {
        List<Map<String,Object>> maps = studentMapper.getStudentCount();
        if(!maps.isEmpty()){
            List clazzList = maps.stream().map(map -> map.get("cname")).toList();
            List dataList = maps.stream().map(map -> map.get("scount")).toList();

            ClazzCountOption clazzCountOption = new ClazzCountOption();
            clazzCountOption.setClazzList(clazzList);
            clazzCountOption.setDataList(dataList);
            return clazzCountOption;
        }
        return null;
    }
}
