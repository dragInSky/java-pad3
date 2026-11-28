package ru.driagin.studentdb.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.driagin.studentdb.entity.Discipline;

public interface DisciplineDao extends JpaRepository<Discipline, Integer> {
}
