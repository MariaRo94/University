package org.example.university.controllers;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.university.dto.DisciplineDto;
import org.example.university.service.DisciplineService;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.web.PagedModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/disciplines")
@Slf4j
@RequiredArgsConstructor
public class DisciplineController {
    private final DisciplineService disciplineService;

    @GetMapping
    public PagedModel<DisciplineDto> getAllDisciplines(@PageableDefault(page = 0, size = 20) Pageable pageable) {
        log.info("Getting all disciplines");
        return new PagedModel<>(disciplineService.getAllDisciplinesByPage(
                pageable.getPageNumber(), pageable.getPageSize()).map(DisciplineDto::from));
    }
}
