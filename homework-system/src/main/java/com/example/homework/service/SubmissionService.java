package com.example.homework.service;

import com.example.homework.entity.Submission;
import com.example.homework.mapper.SubmissionMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SubmissionService {
    private final SubmissionMapper mapper;
    public SubmissionService(SubmissionMapper mapper) { this.mapper = mapper; }

    public Submission find(String studentId, Integer assignmentId) {
        return mapper.find(studentId, assignmentId);
    }

    public void save(Submission submission) {
        mapper.insert(submission);
    }

    public List<Submission> findByStudent(String studentId) {
        return mapper.findByStudent(studentId);
    }

    public List<Submission> findAll() {
        return mapper.findAll();
    }
}
