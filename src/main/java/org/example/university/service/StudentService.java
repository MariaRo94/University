package org.example.university.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.university.entity.Student;
import org.example.university.exceptions.StudentNotFoundException;
import org.example.university.kafka.StudentEvent;
import org.example.university.kafka.StudentEventPublisher;
import org.example.university.repository.StudentRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Slf4j
@Service
@RequiredArgsConstructor
public class StudentService {
    private final StudentRepository studentRepository;
    private final StudentEventPublisher studentEventPublisher;

    @Transactional
    public Student addStudent(Student student) {
        var saved = studentRepository.save(student);
        log.info("Student created with id {}", saved.getId());
        studentEventPublisher.publish(StudentEvent.of(saved.getId(), StudentEvent.EventType.CREATED));
        return saved;
    }

    @Transactional(readOnly = true)
    public Student findStudentById(Long studentId) {
        log.debug("Finding student with id {}", studentId);
        return studentRepository.findById(studentId).orElseThrow(() -> {
            log.error("Student with id {} not found", studentId);
            return new StudentNotFoundException(studentId);
        });
    }


    @Transactional
    public void deleteStudentById(Long studentId) {
        if (!studentRepository.existsById(studentId)) {
            log.error("Cannot delete, student with id {} not found", studentId);
            throw new StudentNotFoundException(studentId);
        }
        studentRepository.deleteById(studentId);
        log.info("Student with id {} deleted", studentId);
        studentEventPublisher.publish(StudentEvent.of(studentId, StudentEvent.EventType.DELETED));
    }

    public Page<Student> findAllStudentsByPage(int page, int size) {
        log.debug("Fetching students page {} with size {}", page, size);
        return studentRepository.findAll(PageRequest.of(page, size));
    }

    @Transactional
    public Student editStudent(Student student) { // mapstruct
        var studentToUpd = findStudentById(student.getId());
        studentToUpd.setName(student.getName());
        studentToUpd.setLastName(student.getLastName());
        studentToUpd.setGroupName(student.getGroupName());
        studentToUpd.setCourseNumber(student.getCourseNumber());
        studentToUpd.setPhoneNumber(student.getPhoneNumber());
        studentToUpd.setEmail(student.getEmail());
        studentToUpd.setEnrollmentDate(student.getEnrollmentDate());
        studentToUpd.setActive(student.isActive());
        log.info("Updating student with id {}", studentToUpd.getId());
        var updated = studentRepository.save(studentToUpd);
        studentEventPublisher.publish(StudentEvent.of(updated.getId(), StudentEvent.EventType.UPDATED));
        return updated;
    }
}
