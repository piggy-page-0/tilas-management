package com.example.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.pojo.Student;
import com.example.pojo.StudentQueryDTO;
import org.apache.ibatis.annotations.*;

import java.util.List;
import java.util.Map;

@Mapper
public interface StudentMapper extends BaseMapper<Student> {

    List<Student> selectByCondition(StudentQueryDTO queryDTO);

    @MapKey("pos")
    List<Map<String,Object>> countStudentDegreeData();

    void deleteByIds(Integer[] ids);

    @Insert("insert into student(name,no,gender,phone,id_card,is_college,address,degree,graduation_date,clazz_id)"+
    "values(#{name},#{no},#{gender},#{phone},#{idCard},#{isCollege},#{address},#{degree},#{graduationDate},#{clazzId})")
    void insertStu(Student student);

    @Select("select * from student where id = #{id}")
    Student selectById(Integer id);

    void update(Student student);

    void updateScoreById(Integer id, Integer score);

    @Select("select c.name cname,count(s.id) scount from student s left join clazz c on clazz_id = c.id group by c.name order by count(s.id) desc")
    List<Map<String, Object>> getStudentCount();
}
