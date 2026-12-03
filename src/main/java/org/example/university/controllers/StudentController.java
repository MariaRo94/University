package org.example.university.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.university.dto.StudentsDto;
import org.example.university.service.StudentService;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.web.PagedModel;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @GetMapping
    public PagedModel<StudentsDto> getAllStudents(@PageableDefault(page = 0, size = 20) Pageable pageable) {
        log.info("Getting all students");
        return new PagedModel<>(studentService.findAllStudentsByPage(
                pageable.getPageNumber(), pageable.getPageSize()).map(StudentsDto::from));
    }

    @GetMapping("/{id}")
    public StudentsDto getStudentById(@PathVariable Long id) {
        log.debug("GET /students/{}", id);
        return StudentsDto.from(studentService.findStudentById(id));
    }

    @PostMapping
    public StudentsDto addStudent(@Valid @RequestBody StudentsDto studentsDto) {
        log.debug("POST /students");
        return StudentsDto.from(studentService.addStudent(studentsDto.toEntity(null)));
    }

    @DeleteMapping("/{id}")
    public void deleteStudentById(@PathVariable Long id) {
        log.debug("DELETE /students/{}", id);
        studentService.deleteStudentById(id);
    }

    @PutMapping("/{id}")
    public StudentsDto updateStudent(@PathVariable Long id, @Valid @RequestBody StudentsDto studentsDto) {
        log.debug("PUT /students/{}", id);
        return StudentsDto.from(studentService.editStudent(studentsDto.toEntity(id)));
    }

}
