package com.example.homework.service;

import com.example.homework.entity.Assignment;
import com.example.homework.mapper.AssignmentMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AssignmentService {
    private final AssignmentMapper mapper;
    public AssignmentService(AssignmentMapper mapper) { this.mapper = mapper; }

    public Assignment findById(Integer id) { return mapper.findById(id); }
    public List<Assignment> findAll() { return mapper.findAll(); }
}
