package com.mypack.student.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mypack.student.Entity.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long>{

    List<Student> findByName(String name);
}
