package org.example.university.controllers;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.university.dto.TeacherDto;
import org.example.university.service.TeacherService;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.web.PagedModel;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/teachers")
@RequiredArgsConstructor
public class TeacherController {

    private final TeacherService teacherService;


    @GetMapping
    public PagedModel<TeacherDto> getAllTeachers(@PageableDefault(page = 0, size = 20) Pageable pageable) {
        log.info("Getting all students");
        return new PagedModel<>(teacherService.getAllTeachersByPage(
                pageable.getPageNumber(), pageable.getPageSize()).map(TeacherDto::from));
    }

    @GetMapping("/{id}")
    public TeacherDto getTeacherById(@PathVariable Long id) {
        log.debug("GET /teachers/{}", id);
        return TeacherDto.from(teacherService.findTeacherById(id));
    }

    @PostMapping
    public TeacherDto createTeacher(@RequestBody TeacherDto teacherDto) {
        log.debug("POST /teachers");
        return TeacherDto.from(teacherService.addTeacher(teacherDto.toEntity(null)));
    }

    @PutMapping("/{id}")
    public TeacherDto updateTeacher(@PathVariable Long id, @RequestBody TeacherDto teacherDto) {
        log.debug("PUT /teachers/{}", id);
        return TeacherDto.from(teacherService.editTeacher(id, teacherDto.toEntity(id)));
    }
}
