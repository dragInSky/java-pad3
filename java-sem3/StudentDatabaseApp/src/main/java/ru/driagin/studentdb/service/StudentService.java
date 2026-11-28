package ru.driagin.studentdb.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.driagin.studentdb.dao.StudentDao;
import ru.driagin.studentdb.entity.Student;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class StudentService {

    private final StudentDao dao;

    public List<Student> findAll() {
        return dao.findAll(Sort.by("id"));
    }

    public Student findById(int id) {
        return requireStudent(id);
    }

    @Transactional
    public Student create(String name, String surname, String faculty, int age) {
        return dao.save(new Student(name, surname, faculty, age));
    }

    @Transactional
    public Student update(int id, String name, String surname, String faculty, int age) {
        Student student = requireStudent(id);
        student.update(name, surname, faculty, age);
        return student;
    }

    @Transactional
    public void delete(int id) {
        dao.delete(requireStudent(id));
    }

    private Student requireStudent(int id) {
        return dao.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Студент с id " + id + " не найден"));
    }
}
