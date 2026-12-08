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
import org.example.university.service.StudentService;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.web.PagedModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Студенты", description = "Управление студентами")
@Slf4j
@RestController
@RequestMapping("/students")
@RequiredArgsConstructor
public class StudentController {

    //todo: более подробные логи

    private final StudentService studentService;

    @Operation(summary = "Получить список студентов", description = "Возвращает студентов постранично")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Страница студентов")
    })
    @GetMapping
    public PagedModel<StudentResponse> getAllStudents(@PageableDefault(page = 0, size = 20) Pageable pageable) {
        log.info("Getting all students");
        return new PagedModel<>(studentService.findAllStudentsByPage(
                pageable.getPageNumber(), pageable.getPageSize()).map(StudentResponse::from));
    }

    @Operation(summary = "Получить студента по id")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Студент найден"),
            @ApiResponse(responseCode = "404", description = "Студент не найден", content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    @GetMapping("/{id}")
    public StudentResponse getStudentById(@PathVariable Long id) {
        log.debug("GET /students/{}", id);
        return StudentResponse.from(studentService.findStudentById(id));
    }

    // Request/Response - Controller -> DTO-sercice-> Entity-repository ===
    @Operation(summary = "Создать студента")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Студент создан"),
            @ApiResponse(responseCode = "400", description = "Ошибка валидации", content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    @PostMapping
    public ResponseEntity<StudentResponse> addStudent(@Valid @RequestBody StudentRequest studentRequest) {
        log.debug("POST /students");
        var createdStudent = StudentResponse.from(studentService.addStudent(studentRequest.toEntity()));
        return ResponseEntity.status(HttpStatus.CREATED).body(createdStudent);
    }

    @Operation(summary = "Удалить студента")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Студент удалён"),
            @ApiResponse(responseCode = "404", description = "Студент не найден", content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    @DeleteMapping("/{id}")
    public void deleteStudentById(@PathVariable Long id) {
        log.debug("DELETE /students/{}", id);
        studentService.deleteStudentById(id);
    }

    @Operation(summary = "Обновить студента")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Студент обновлён"),
            @ApiResponse(responseCode = "400", description = "Ошибка валидации", content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Студент не найден", content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    @PutMapping("/{id}")
    public StudentResponse updateStudent(@PathVariable Long id, @Valid @RequestBody StudentRequest studentRequest) {
        log.debug("PUT /students/{}", id);
        return StudentResponse.from(studentService.editStudent(studentRequest.toEntity(id)));
    }
}
