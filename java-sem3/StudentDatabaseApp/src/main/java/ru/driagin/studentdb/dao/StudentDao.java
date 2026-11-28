package ru.driagin.studentdb.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.driagin.studentdb.entity.Student;

public interface StudentDao extends JpaRepository<Student, Integer> {
}
