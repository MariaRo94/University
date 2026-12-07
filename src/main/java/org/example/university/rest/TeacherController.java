package org.example.university.rest;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.university.service.TeacherService;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.web.PagedModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/teachers")
@RequiredArgsConstructor
public class TeacherController {

    private final TeacherService teacherService;


    @GetMapping
    public PagedModel<TeacherResponse> getAllTeachers(@PageableDefault(page = 0, size = 20) Pageable pageable) {
        log.info("Getting all teachers");
        return new PagedModel<>(teacherService.getAllTeachersByPage(
                pageable.getPageNumber(), pageable.getPageSize()).map(TeacherResponse::from));
    }

    @GetMapping("/{id}")
    public TeacherResponse getTeacherById(@PathVariable Long id) {
        log.debug("GET /teachers/{}", id);
        return TeacherResponse.from(teacherService.findTeacherById(id));
    }

    @PostMapping
    public ResponseEntity<TeacherResponse> createTeacher(@Valid @RequestBody TeacherRequest teacherRequest) {
        log.debug("POST /teachers");
        var createdTeacher = TeacherResponse.from(teacherService.addTeacher(teacherRequest.toEntity()));
        return ResponseEntity.status(HttpStatus.CREATED).body(createdTeacher);
    }

    @PutMapping("/{id}")
    public TeacherResponse updateTeacher(@PathVariable Long id, @Valid @RequestBody TeacherRequest teacherRequest) {
        log.debug("PUT /teachers/{}", id);
        return TeacherResponse.from(teacherService.editTeacher(id, teacherRequest.toEntity(id)));
    }
}
