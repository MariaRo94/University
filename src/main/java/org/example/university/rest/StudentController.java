package org.example.university.rest;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.university.service.StudentService;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.web.PagedModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/students")
@RequiredArgsConstructor
public class StudentController {

    //todo: более подробные логи

    private final StudentService studentService;

    @GetMapping
    public PagedModel<StudentResponse> getAllStudents(@PageableDefault(page = 0, size = 20) Pageable pageable) {
        log.info("Getting all students");
        return new PagedModel<>(studentService.findAllStudentsByPage(
                pageable.getPageNumber(), pageable.getPageSize()).map(StudentResponse::from));
    }

    @GetMapping("/{id}")
    public StudentResponse getStudentById(@PathVariable Long id) {
        log.debug("GET /students/{}", id);
        return StudentResponse.from(studentService.findStudentById(id));
    }

    // Request/Response - Controller -> DTO-sercice-> Entity-repository ===
    @PostMapping
    public ResponseEntity<StudentResponse> addStudent(@Valid @RequestBody StudentRequest studentRequest) {
        log.debug("POST /students");
        var createdStudent = StudentResponse.from(studentService.addStudent(studentRequest.toEntity()));
        return ResponseEntity.status(HttpStatus.CREATED).body(createdStudent);
    }

    @DeleteMapping("/{id}")
    public void deleteStudentById(@PathVariable Long id) {
        log.debug("DELETE /students/{}", id);
        studentService.deleteStudentById(id);
    }

    @PutMapping("/{id}")
    public StudentResponse updateStudent(@PathVariable Long id, @Valid @RequestBody StudentRequest studentRequest) {
        log.debug("PUT /students/{}", id);
        return StudentResponse.from(studentService.editStudent(studentRequest.toEntity(id)));
    }
}
