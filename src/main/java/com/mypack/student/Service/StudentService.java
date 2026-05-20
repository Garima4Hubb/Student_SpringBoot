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

    public Student saveStudent(Student student){
        return repository.save(student);
    }

    public List<Student> saveStudents(List<Student> students){
        return repository.saveAll(students);
    }

    public List<Student> getStudents(){
        return repository.findAll();
    }

    public Student getStudentById(Long id){
        return repository.findById(id).orElseThrow(()-> new RuntimeException("Student not found"));
    }

    public Student updateStudent(Long id, Student student){
        Student studentexist= repository.findById(id).orElseThrow(()->new RuntimeException("User Not Found with this id"));

        if(studentexist!=null){
            studentexist.setName(student.getName());
            studentexist.setAge(student.getAge());
            studentexist.setAddress(student.getAddress());

            return repository.save(studentexist);
        }
        return null;
    }

        public String deleteStudent(Long id){
            repository.deleteById(id);
            return "student deleted successfully";
        }

        public List<Student> findStudentByName(String name){
            return repository.findByName(name);
        }
    
}
