package ru.driagin.studentdb.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.driagin.studentdb.dao.DisciplineDao;
import ru.driagin.studentdb.entity.Discipline;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class DisciplineService {

    private final DisciplineDao dao;

    public List<Discipline> findAll() {
        return dao.findAll(Sort.by("id"));
    }

    public Discipline findById(int id) {
        return requireDiscipline(id);
    }

    @Transactional
    public Discipline create(String name, int hours) {
        return dao.save(new Discipline(name, hours));
    }

    @Transactional
    public Discipline update(int id, String name, int hours) {
        Discipline discipline = requireDiscipline(id);
        discipline.update(name, hours);
        return discipline;
    }

    @Transactional
    public void delete(int id) {
        dao.delete(requireDiscipline(id));
    }

    private Discipline requireDiscipline(int id) {
        return dao.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Дисциплина с id " + id + " не найдена"));
    }
}
