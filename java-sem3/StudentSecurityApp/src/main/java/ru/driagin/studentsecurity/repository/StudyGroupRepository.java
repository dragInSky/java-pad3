package ru.driagin.studentsecurity.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.driagin.studentsecurity.entity.StudyGroup;

public interface StudyGroupRepository extends JpaRepository<StudyGroup, Integer> {
}
