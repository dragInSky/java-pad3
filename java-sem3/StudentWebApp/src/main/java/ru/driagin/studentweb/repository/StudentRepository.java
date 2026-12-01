package ru.driagin.studentweb.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.driagin.studentweb.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Integer> {
}
