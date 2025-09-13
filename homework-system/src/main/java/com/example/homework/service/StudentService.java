package com.example.homework.service;

import com.example.homework.entity.Student;
import com.example.homework.mapper.StudentMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    private final StudentMapper mapper;
    public StudentService(StudentMapper mapper) { this.mapper = mapper; }

    public Student login(String id, String password) {
        Student s = mapper.findById(id);
        if (s != null && s.getPassword().equals(password)) {
            return s;
        }
        return null;
    }

    public List<Student> findAll() {
        return mapper.findAll();
    }
}
