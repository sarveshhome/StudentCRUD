package com.student.infrastructure.repository;

import com.student.domain.model.Student;
import com.student.domain.repository.StudentRepository;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

@Repository
public class InMemoryStudentRepository implements StudentRepository {

    private final Map<Integer, Student> store = new HashMap<>();
    private final AtomicInteger idCounter = new AtomicInteger(1);

    @Override
    public Student save(Student student) {
        student.setId(idCounter.getAndIncrement());
        store.put(student.getId(), student);
        return student;
    }

    @Override
    public Optional<Student> findById(int id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public List<Student> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public Student update(Student student) {
        if (!store.containsKey(student.getId())) {
            throw new NoSuchElementException("Student not found with id: " + student.getId());
        }
        store.put(student.getId(), student);
        return student;
    }

    @Override
    public boolean deleteById(int id) {
        return store.remove(id) != null;
    }
}
