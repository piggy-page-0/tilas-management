package com.example.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.pojo.Clazz;
import com.example.pojo.ClazzQueryParam;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@Mapper
public interface ClazzMapper extends BaseMapper<Clazz> {

    public List<Clazz> list(ClazzQueryParam param);

    @Delete("delete from clazz where id=#{id}")
    public void delete(Integer id);

    public void save(Clazz clazz);

    @Select("select * from clazz where id=#{id}")
    public Clazz getInfo(Integer id);

    public void update(Clazz clazz);

    @Select("SELECT COUNT(*) FROM clazz WHERE name = #{name} AND id != #{id}")
    int countByNameExcludeId(@Param("name") String name, @Param("id") Integer id);

    @Select("SELECT * FROM clazz")
    public List<Clazz> findAll();

}
