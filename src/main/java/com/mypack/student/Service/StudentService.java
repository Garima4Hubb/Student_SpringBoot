package com.mypack.student.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mypack.student.Entity.Student;
import com.mypack.student.Repository.StudentRepository;

@Service
public class StudentService {

    @Autowired
    public StudentRepository repository;

    public List<Student> saveStudents(List<Student> students){
        return repository.saveAll(students);
    }

    public List<Student> getStudents(){
        return repository.findAll();
    }

    public Student getStudentById(Long id){
        return repository.findById(id).orElseThrow(()-> new RuntimeException("Student not found"));
    }
}
