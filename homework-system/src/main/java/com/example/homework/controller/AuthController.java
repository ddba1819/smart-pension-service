package com.example.homework.controller;

import com.example.homework.entity.Student;
import com.example.homework.service.StudentService;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class AuthController {
    private final StudentService studentService;
    public AuthController(StudentService studentService) { this.studentService = studentService; }

    @PostMapping("/login")
    public Map<String, String> login(@RequestParam String studentId,
                                     @RequestParam String password,
                                     HttpSession session) {
        Student s = studentService.login(studentId, password);
        if (s == null) {
            throw new RuntimeException("用户名或密码错误");
        }
        session.setAttribute("user", s);
        return Map.of("message", "login success");
    }
}
