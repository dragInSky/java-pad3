package ru.driagin.studentweb.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.driagin.studentweb.entity.StudyGroup;

public interface StudyGroupRepository extends JpaRepository<StudyGroup, Integer> {
}
