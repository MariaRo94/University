package org.example.university.rest;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.university.exceptions.ErrorResponse;
import org.example.university.service.DisciplineService;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.web.PagedModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Дисциплины", description = "Управление дисциплинами")
@RestController
@RequestMapping("/disciplines")
@Slf4j
@RequiredArgsConstructor
public class DisciplineController {
    private final DisciplineService disciplineService;

    @Operation(summary = "Получить список дисциплин", description = "Возвращает дисциплины постранично")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Страница дисциплин")
    })
    @GetMapping
    public PagedModel<DisciplineResponse> getAllDisciplines(@PageableDefault(page = 0, size = 20) Pageable pageable) {
        log.info("Getting all disciplines");
        return new PagedModel<>(disciplineService.getAllDisciplinesByPage(
                pageable.getPageNumber(), pageable.getPageSize()).map(DisciplineResponse::from));
    }

    @Operation(summary = "Создать дисциплину")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Дисциплина создана"),
            @ApiResponse(responseCode = "400", description = "Ошибка валидации", content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    @PostMapping
    public ResponseEntity<DisciplineResponse> createDiscipline(@Valid @RequestBody DisciplineRequest disciplineRequest) {
        log.debug("POST /disciplines");
        var createdDiscipline = DisciplineResponse.from(disciplineService.addDiscipline(disciplineRequest.toEntity()));
        return ResponseEntity.status(HttpStatus.CREATED).body(createdDiscipline);
    }

    @Operation(summary = "Обновить дисциплину")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Дисциплина обновлена"),
            @ApiResponse(responseCode = "400", description = "Ошибка валидации", content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Дисциплина не найдена", content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    @PutMapping("/{id}")
    public DisciplineResponse updateDiscipline(@PathVariable Long id, @Valid @RequestBody DisciplineRequest disciplineRequest) {
        log.debug("PUT /disciplines/{}", id);
        return DisciplineResponse.from(disciplineService.updateDiscipline(disciplineRequest.toEntity(id)));
    }

    @Operation(summary = "Удалить дисциплину")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Дисциплина удалена"),
            @ApiResponse(responseCode = "404", description = "Дисциплина не найдена", content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteDiscipline(@PathVariable Long id) {
        log.debug("DELETE /disciplines/{}", id);
        disciplineService.deleteDiscipline(id);
    }
}
