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
import org.example.university.service.TeacherService;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.web.PagedModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Преподаватели", description = "Управление преподавателями")
@Slf4j
@RestController
@RequestMapping("/teachers")
@RequiredArgsConstructor
public class TeacherController {

    private final TeacherService teacherService;


    @Operation(summary = "Получить список преподавателей", description = "Возвращает преподавателей постранично")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Страница преподавателей")
    })
    @GetMapping
    public PagedModel<TeacherResponse> getAllTeachers(@PageableDefault(page = 0, size = 20) Pageable pageable) {
        log.info("Getting all teachers");
        return new PagedModel<>(teacherService.getAllTeachersByPage(
                pageable.getPageNumber(), pageable.getPageSize()).map(TeacherResponse::from));
    }

    @Operation(summary = "Получить преподавателя по id")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Преподаватель найден"),
            @ApiResponse(responseCode = "404", description = "Преподаватель не найден", content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    @GetMapping("/{id}")
    public TeacherResponse getTeacherById(@PathVariable Long id) {
        log.debug("GET /teachers/{}", id);
        return TeacherResponse.from(teacherService.findTeacherById(id));
    }

    @Operation(summary = "Создать преподавателя")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Преподаватель создан"),
            @ApiResponse(responseCode = "400", description = "Ошибка валидации", content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    @PostMapping
    public ResponseEntity<TeacherResponse> createTeacher(@Valid @RequestBody TeacherRequest teacherRequest) {
        log.debug("POST /teachers");
        var createdTeacher = TeacherResponse.from(teacherService.addTeacher(teacherRequest.toEntity()));
        return ResponseEntity.status(HttpStatus.CREATED).body(createdTeacher);
    }

    @Operation(summary = "Обновить преподавателя")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Преподаватель обновлён"),
            @ApiResponse(responseCode = "400", description = "Ошибка валидации", content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Преподаватель не найден", content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    @PutMapping("/{id}")
    public TeacherResponse updateTeacher(@PathVariable Long id, @Valid @RequestBody TeacherRequest teacherRequest) {
        log.debug("PUT /teachers/{}", id);
        return TeacherResponse.from(teacherService.editTeacher(id, teacherRequest.toEntity(id)));
    }
}
