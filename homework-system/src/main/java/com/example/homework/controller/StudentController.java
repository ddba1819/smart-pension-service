package com.example.homework.controller;

import com.example.homework.entity.Assignment;
import com.example.homework.entity.Student;
import com.example.homework.entity.Submission;
import com.example.homework.service.AssignmentService;
import com.example.homework.service.SubmissionService;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/student")
public class StudentController {
    private final SubmissionService submissionService;
    private final AssignmentService assignmentService;

    public StudentController(SubmissionService submissionService,
                             AssignmentService assignmentService) {
        this.submissionService = submissionService;
        this.assignmentService = assignmentService;
    }

    @GetMapping("/submissions")
    public List<Submission> mySubmissions(HttpSession session) {
        Student user = (Student) session.getAttribute("user");
        return submissionService.findByStudent(user.getStudentId());
    }

    @PostMapping("/submit")
    public Map<String, String> submit(@RequestParam Integer assignmentId,
                                      @RequestParam("file") MultipartFile file,
                                      HttpSession session) throws IOException {
        Student user = (Student) session.getAttribute("user");
        if (submissionService.find(user.getStudentId(), assignmentId) != null) {
            throw new RuntimeException("只能提交一次");
        }
        Assignment assignment = assignmentService.findById(assignmentId);
        if (assignment == null) {
            throw new RuntimeException("作业不存在");
        }
        if (assignment.getDeadline() != null && LocalDateTime.now().isAfter(assignment.getDeadline())) {
            throw new RuntimeException("已过截止时间");
        }
        String original = file.getOriginalFilename();
        String ext = org.springframework.util.StringUtils.getFilenameExtension(original);
        if (ext == null || !ext.matches("(?i)pdf|doc|docx|zip")) {
            throw new RuntimeException("文件类型不允许");
        }
        Path uploadDir = Paths.get("homework-system", "uploads");
        Files.createDirectories(uploadDir);
        String newName = user.getStudentId() + "_" + System.currentTimeMillis() + "_" + original;
        Path target = uploadDir.resolve(newName);
        file.transferTo(target);
        Submission s = new Submission();
        s.setStudentId(user.getStudentId());
        s.setAssignmentId(assignmentId);
        s.setFileName(newName);
        s.setSubmitTime(LocalDateTime.now());
        s.setStatus("submitted");
        submissionService.save(s);
        return Map.of("message", "submitted");
    }
}
