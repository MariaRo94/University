package org.example.university.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.university.entity.Teacher;
import org.example.university.exceptions.TeacherNotFoundException;
import org.example.university.repository.TeacherRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class TeacherService {

    private final TeacherRepository teacherRepository;

    public Page<Teacher> getAllTeachersByPage(int page, int size) {
        log.debug("Fetching teachers page {} with size {}", page, size);
        return teacherRepository.findAll(PageRequest.of(page, size));
    }

    public Teacher addTeacher(Teacher teacher) {
        log.info("Adding teacher with id {}", teacher.getId());
        return teacherRepository.save(teacher);
    }

    public Teacher findTeacherById(Long id) {
        log.debug("Fetching teacher with id {}", id);
        return teacherRepository.findById(id).orElseThrow(() -> {
            log.warn("Teacher with id {} not found", id);
            return new TeacherNotFoundException(id);
        });
    }

    public Teacher editTeacher(Long id, Teacher entity) {
        var teacherToUpd = findTeacherById(id);
        teacherToUpd.setLastName(entity.getLastName());
        return teacherRepository.save(entity);
    }

    public  void deleteTeacher(Long teacherId) {
        log.debug("Deleting teacher with id {}", teacherId);
        if(!teacherRepository.existsById(teacherId)) {
            throw  new TeacherNotFoundException(teacherId);
        }
        else {
            teacherRepository.deleteById(teacherId);
        }
    }
}
