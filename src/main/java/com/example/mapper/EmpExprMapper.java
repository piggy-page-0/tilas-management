package com.example.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.pojo.EmpExpr;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface EmpExprMapper extends BaseMapper<EmpExpr> {
    void insertBatch(List<EmpExpr> exprList);

    public void deleteExpr(Integer[] ids);
}
