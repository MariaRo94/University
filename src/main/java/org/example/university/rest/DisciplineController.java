package org.example.university.rest;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.university.service.DisciplineService;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.web.PagedModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/disciplines")
@Slf4j
@RequiredArgsConstructor
public class DisciplineController {
    private final DisciplineService disciplineService;

    @GetMapping
    public PagedModel<DisciplineResponse> getAllDisciplines(@PageableDefault(page = 0, size = 20) Pageable pageable) {
        log.info("Getting all disciplines");
        return new PagedModel<>(disciplineService.getAllDisciplinesByPage(
                pageable.getPageNumber(), pageable.getPageSize()).map(DisciplineResponse::from));
    }

    @PostMapping
    public ResponseEntity<DisciplineResponse> createDiscipline(@Valid @RequestBody DisciplineRequest disciplineRequest) {
        log.debug("POST /disciplines");
        var createdDiscipline = DisciplineResponse.from(disciplineService.addDiscipline(disciplineRequest.toEntity()));
        return ResponseEntity.status(HttpStatus.CREATED).body(createdDiscipline);
    }

    @PutMapping("/{id}")
    public DisciplineResponse updateDiscipline(@PathVariable Long id, @Valid @RequestBody DisciplineRequest disciplineRequest) {
        log.debug("PUT /disciplines/{}", id);
        return DisciplineResponse.from(disciplineService.updateDiscipline(disciplineRequest.toEntity(id)));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteDiscipline(@PathVariable Long id) {
        log.debug("DELETE /disciplines/{}", id);
        disciplineService.deleteDiscipline(id);
    }
}
