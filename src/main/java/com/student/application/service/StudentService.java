package com.student.application.service;

import com.student.application.dto.StudentDTO;
import com.student.domain.model.Student;
import com.student.domain.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public StudentDTO create(StudentDTO dto) {
        return toDTO(repository.save(toEntity(dto)));
    }

    public Optional<StudentDTO> getById(int id) {
        return repository.findById(id).map(this::toDTO);
    }

    public List<StudentDTO> getAll() {
        return repository.findAll().stream().map(this::toDTO).collect(Collectors.toList());
    }

    public StudentDTO update(StudentDTO dto) {
        return toDTO(repository.update(toEntity(dto)));
    }

    public boolean delete(int id) {
        return repository.deleteById(id);
    }

    private Student toEntity(StudentDTO dto) {
        return new Student(dto.getId(), dto.getName(), dto.getAge(), dto.getEmail());
    }

    private StudentDTO toDTO(Student s) {
        return new StudentDTO(s.getId(), s.getName(), s.getAge(), s.getEmail());
    }
}
