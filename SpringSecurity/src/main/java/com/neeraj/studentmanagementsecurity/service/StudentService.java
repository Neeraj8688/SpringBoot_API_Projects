package com.neeraj.studentmanagementsecurity.service;

import com.neeraj.studentmanagementsecurity.model.Student;
import com.neeraj.studentmanagementsecurity.repo.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    @Autowired
    private StudentRepository studentRepository;

    public Student save(Student student){
        return studentRepository.save(student);
    }

    public List<Student> getAllStudents(){
        return studentRepository.findAll();
    }
}
