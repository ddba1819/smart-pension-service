package com.example.homework.mapper;

import com.example.homework.entity.Submission;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface SubmissionMapper {
    @Select("select * from submissions where student_id = #{studentId} and assignment_id = #{assignmentId}")
    Submission find(@Param("studentId") String studentId, @Param("assignmentId") Integer assignmentId);

    @Insert("insert into submissions (student_id, assignment_id, file_name, submit_time, status) " +
            "values (#{studentId}, #{assignmentId}, #{fileName}, #{submitTime}, #{status})")
    int insert(Submission submission);

    @Select("select * from submissions where student_id = #{studentId}")
    List<Submission> findByStudent(String studentId);

    @Select("select * from submissions")
    List<Submission> findAll();
}
