package com.example.homework.controller;

import com.example.homework.entity.Student;
import com.example.homework.entity.Submission;
import com.example.homework.service.StudentService;
import com.example.homework.service.SubmissionService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/admin")
public class AdminController {
    private final SubmissionService submissionService;
    private final StudentService studentService;

    public AdminController(SubmissionService submissionService, StudentService studentService) {
        this.submissionService = submissionService;
        this.studentService = studentService;
    }

    @GetMapping("/submissions")
    public List<Submission> all() {
        return submissionService.findAll();
    }

    @GetMapping("/status/{assignmentId}")
    public Map<String, List<String>> status(@PathVariable Integer assignmentId) {
        List<Student> students = studentService.findAll();
        Set<String> submitted = submissionService.findAll().stream()
                .filter(s -> s.getAssignmentId().equals(assignmentId))
                .map(Submission::getStudentId)
                .collect(Collectors.toSet());
        List<String> submittedList = students.stream()
                .filter(s -> submitted.contains(s.getStudentId()))
                .map(Student::getStudentId)
                .collect(Collectors.toList());
        List<String> unsubmittedList = students.stream()
                .filter(s -> !submitted.contains(s.getStudentId()))
                .map(Student::getStudentId)
                .collect(Collectors.toList());
        Map<String, List<String>> result = new HashMap<>();
        result.put("submitted", submittedList);
        result.put("unsubmitted", unsubmittedList);
        return result;
    }
}
