package com.example.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.pojo.Duty;
import com.example.pojo.DutyQueryDTO;
import com.example.pojo.DutyVO;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface DutyMapper extends BaseMapper<Duty> {

    List<DutyVO> selectByCondition(DutyQueryDTO queryDTO);

    void deleteByIds(Integer[] ids);


    DutyVO selectById(Integer id);

    //void update(Duty duty);

}
