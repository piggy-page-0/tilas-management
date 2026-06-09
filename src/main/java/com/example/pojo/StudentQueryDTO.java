package com.example.pojo;

public class StudentQueryDTO {
    private String name;      // 学员姓名
    private Integer degree;   // 学历(1:初中,2:高中,3:大专,4:本科,5:硕士,6:博士)
    private Integer clazzId;  // 班级ID
    private Integer page = 1;     // 页码，默认1
    private Integer pageSize = 10; // 每页记录数，默认10

    public StudentQueryDTO(String name, Integer degree, Integer clazzId, Integer page, Integer pageSize) {
        this.name = name;
        this.degree = degree;
        this.clazzId = clazzId;
        this.page = page;
        this.pageSize = pageSize;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getDegree() {
        return degree;
    }

    public void setDegree(Integer degree) {
        this.degree = degree;
    }

    public Integer getClazzId() {
        return clazzId;
    }

    public void setClazzId(Integer clazzId) {
        this.clazzId = clazzId;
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
