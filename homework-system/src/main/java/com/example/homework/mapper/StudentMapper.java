package com.example.homework.mapper;

import com.example.homework.entity.Student;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface StudentMapper {
    @Select("select * from students where student_id = #{id}")
    Student findById(String id);

    @Select("select * from students")
    List<Student> findAll();
}
