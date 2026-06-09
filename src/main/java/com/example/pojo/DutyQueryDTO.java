package com.example.pojo;

import lombok.Data;
import java.time.LocalDate;

@Data
public class DutyQueryDTO {
    private String studentName;    // 学员姓名
    private Integer clazzId;       // 班级ID
    private LocalDate dutyDate;    // 值日日期
    private Integer dutyDay;       // 星期几

    // 分页参数
    private Integer page = 1;
    private Integer pageSize = 10;

    public DutyQueryDTO(String studentName, Integer clazzId, LocalDate dutyDate, Integer dutyDay, Integer page, Integer pageSize) {
        this.studentName = studentName;
        this.clazzId = clazzId;
        this.dutyDate = dutyDate;
        this.dutyDay = dutyDay;
        this.page = page;
        this.pageSize = pageSize;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public Integer getClazzId() {
        return clazzId;
    }

    public void setClazzId(Integer clazzId) {
        this.clazzId = clazzId;
    }

    public LocalDate getDutyDate() {
        return dutyDate;
    }

    public void setDutyDate(LocalDate dutyDate) {
        this.dutyDate = dutyDate;
    }

    public Integer getDutyDay() {
        return dutyDay;
    }

    public void setDutyDay(Integer dutyDay) {
        this.dutyDay = dutyDay;
    }

    public Integer getPage() {
        return page;
    }

    public void setPage(Integer page) {
        this.page = page;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }
}