package org.example.university.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.university.entity.Teacher;
import org.example.university.exceptions.TeacherNotFoundException;
import org.example.university.kafka.TeacherEvent;
import org.example.university.kafka.TeacherEventPublisher;
import org.example.university.repository.TeacherRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class TeacherService {

    private final TeacherRepository teacherRepository;
    private final TeacherEventPublisher teacherEventPublisher;

    public Page<Teacher> getAllTeachersByPage(int page, int size) {
        log.debug("Fetching teachers page {} with size {}", page, size);
        return teacherRepository.findAll(PageRequest.of(page, size));
    }

    @Transactional
    public Teacher addTeacher(Teacher teacher) {
        log.info("Adding teacher with id {}", teacher.getId());
        var saved = teacherRepository.save(teacher);
        teacherEventPublisher.publish(TeacherEvent.of(saved.getId(), TeacherEvent.EventType.CREATED));
        return saved;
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

    @Transactional
    public void deleteTeacher(Long teacherId) {
        log.debug("Deleting teacher with id {}", teacherId);
        if (!teacherRepository.existsById(teacherId)) {
            throw new TeacherNotFoundException(teacherId);
        }
        teacherRepository.deleteById(teacherId);
        teacherEventPublisher.publish(TeacherEvent.of(teacherId, TeacherEvent.EventType.DELETED));
    }
}
