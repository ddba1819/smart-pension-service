package com.example.homework.mapper;

import com.example.homework.entity.Assignment;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface AssignmentMapper {
    @Select("select * from assignments where id = #{id}")
    Assignment findById(Integer id);

    @Select("select * from assignments")
    List<Assignment> findAll();
}
