package ru.driagin.studentsecurity.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.driagin.studentsecurity.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Integer> {
}
