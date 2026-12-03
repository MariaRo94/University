package org.example.university.service;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.university.entity.Discipline;
import org.example.university.exceptions.DisciplineNotFoundException;
import org.example.university.repository.DisciplineRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class DisciplineService {
    private final DisciplineRepository disciplineRepository;


    public Page<Discipline> getAllDisciplinesByPage(int pageNumber, int pageSize) {
        return disciplineRepository.findAll(PageRequest.of(pageNumber, pageSize));
    }

    public Discipline getDisciplineById(Long disciplineId) {
        log.debug("Getting discipline with id {}", disciplineId);
        return disciplineRepository.findById(disciplineId)
                .orElseThrow(() -> {
                    log.warn("Discipline with id {} not found", disciplineId);
                    return new DisciplineNotFoundException(disciplineId);
                });

    }
}
