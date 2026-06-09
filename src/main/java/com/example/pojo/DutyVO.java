package com.example.pojo;

import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class DutyVO {
    private Integer id;
    private LocalDate dutyDate;        // 值日日期
    private Integer studentId;         // 值日学员ID
    private Integer dutyDay;           // 星期几 1-7
    private Integer clazzId;           // 班级ID

    // 关联查询字段 - 使用不同的属性名避免冲突
    private String stuName;           // 学员姓名（注意：不使用studentName）
    private String stuNo;             // 学员学号（注意：不使用studentNo）
    private String clazzName;         // 班级名称

    private LocalDateTime createTime;
    private LocalDateTime updateTime;

    public DutyVO() {
    }

    public DutyVO(Integer id, LocalDate dutyDate, Integer studentId, Integer dutyDay, Integer clazzId, String stuName, String stuNo, String clazzName, LocalDateTime createTime, LocalDateTime updateTime) {
        this.id = id;
        this.dutyDate = dutyDate;
        this.studentId = studentId;
        this.dutyDay = dutyDay;
        this.clazzId = clazzId;
        this.stuName = stuName;
        this.stuNo = stuNo;
        this.clazzName = clazzName;
        this.createTime = createTime;
        this.updateTime = updateTime;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public LocalDate getDutyDate() {
        return dutyDate;
    }

    public void setDutyDate(LocalDate dutyDate) {
        this.dutyDate = dutyDate;
    }

    public Integer getStudentId() {
        return studentId;
    }

    public void setStudentId(Integer studentId) {
        this.studentId = studentId;
    }

    public Integer getDutyDay() {
        return dutyDay;
    }

    public void setDutyDay(Integer dutyDay) {
        this.dutyDay = dutyDay;
    }

    public Integer getClazzId() {
        return clazzId;
    }

    public void setClazzId(Integer clazzId) {
        this.clazzId = clazzId;
    }

    public String getStuName() {
        return stuName;
    }

    public void setStuName(String stuName) {
        this.stuName = stuName;
    }

    public String getStuNo() {
        return stuNo;
    }

    public void setStuNo(String stuNo) {
        this.stuNo = stuNo;
    }

    public String getClazzName() {
        return clazzName;
    }

    public void setClazzName(String clazzName) {
        this.clazzName = clazzName;
    }

    public LocalDateTime getCreateTime() {
        return createTime;
    }

    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }

    public LocalDateTime getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(LocalDateTime updateTime) {
        this.updateTime = updateTime;
    }
}