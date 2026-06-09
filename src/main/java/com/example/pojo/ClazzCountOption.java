package com.example.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * 班级人数统计
 */

public class ClazzCountOption {
    private List clazzList; //职位列表
    private List dataList; //人数列表

    public List getClazzList() {
        return clazzList;
    }

    public void setClazzList(List clazzList) {
        this.clazzList = clazzList;
    }

    public List getDataList() {
        return dataList;
    }

    public void setDataList(List dataList) {
        this.dataList = dataList;
    }

    public ClazzCountOption(List clazzList, List dataList) {
        this.clazzList = clazzList;
        this.dataList = dataList;
    }

    public ClazzCountOption() {
    }
}
