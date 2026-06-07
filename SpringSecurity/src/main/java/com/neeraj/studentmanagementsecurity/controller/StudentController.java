package com.neeraj.studentmanagementsecurity.controller;

import com.neeraj.studentmanagementsecurity.model.Student;
import com.neeraj.studentmanagementsecurity.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {
    @Autowired
    private StudentService studentService;

    @PostMapping
    public Student saveStudent(
            @RequestBody Student student){

        return studentService.save(student);
    }

    @GetMapping
    public List<Student> getAllStudents(){

        return studentService.getAllStudents();
    }

}
