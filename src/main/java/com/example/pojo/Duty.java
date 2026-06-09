package com.example.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@TableName("duty")
public class Duty {
    @TableId(type = IdType.AUTO)
    private Integer id;
    private LocalDate dutyDate;        // 值日日期
    private Integer studentId;         // 值日学员ID
    private Integer dutyDay;           // 星期几 1-7
    private Integer clazzId;           // 班级ID

    // 关联查询字段
    private String studentName;        // 学员姓名
    private String studentNo;          // 学员学号
    private String clazzName;          // 班级名称

    private LocalDateTime createTime;
    private LocalDateTime updateTime;

    public Duty(Integer id, LocalDate dutyDate, Integer studentId, Integer dutyDay, Integer clazzId, String studentName, String studentNo, String clazzName, LocalDateTime createTime, LocalDateTime updateTime) {
        this.id = id;
        this.dutyDate = dutyDate;
        this.studentId = studentId;
        this.dutyDay = dutyDay;
        this.clazzId = clazzId;
        this.studentName = studentName;
        this.studentNo = studentNo;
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

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getStudentNo() {
        return studentNo;
    }

    public void setStudentNo(String studentNo) {
        this.studentNo = studentNo;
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

