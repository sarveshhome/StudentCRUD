package com.student.domain.repository;

import com.student.domain.model.Student;
import java.util.List;
import java.util.Optional;

public interface StudentRepository {
    Student save(Student student);
    Optional<Student> findById(int id);
    List<Student> findAll();
    Student update(Student student);
    boolean deleteById(int id);
}
