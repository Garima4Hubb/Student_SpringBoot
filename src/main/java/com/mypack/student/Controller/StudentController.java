package com.mypack.student.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.mypack.student.Entity.Student;
import com.mypack.student.Service.StudentService;

@RestController
public class StudentController {


    @Autowired
    StudentService service;

    @PostMapping("/savestudent")
    public Student saveStudent(@RequestBody Student student){
        return service.saveStudent(student);
    }

    @PostMapping("/savestudents")
   public List<Student> saveStudents(@RequestBody List<Student> students){
        return service.saveStudents(students);
    }

    @GetMapping("/getstudents")
    public List<Student> getStudents(){
        return service.getStudents();
    }

    @GetMapping("/student/{id}")
    public Student getStudentById(@PathVariable Long id){
        return service.getStudentById(id);
    }

    @PutMapping("/update/{id}")
    public Student updateStudent(@PathVariable Long id, @RequestBody Student student){
        return service.updateStudent(id, student);
    }

    @DeleteMapping("/delete/{id}")
        public String deleteStudent(@PathVariable Long id){
            service.deleteStudent(id);
            return "student deleted successfully";
        }

        @GetMapping("/byname/{name}")
        public List<Student> findStudentByName(@PathVariable String name){
            return service.findStudentByName(name);
        }
}
