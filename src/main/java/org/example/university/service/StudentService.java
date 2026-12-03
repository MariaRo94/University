package org.example.university.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.university.entity.Student;
import org.example.university.exceptions.StudentNotFoundException;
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

    @Transactional
    public Student addStudent(Student student) {
        var saved = studentRepository.save(student);
        log.info("Student created with id {}", saved.getId());
        return saved;
    }

    @Transactional(readOnly = true)
    public Student findStudentById(Long studentId) {
        log.debug("Finding student with id {}", studentId);
        return studentRepository.findById(studentId).orElseThrow(() -> {
            log.warn("Student with id {} not found", studentId);
            return new StudentNotFoundException(studentId);
        });
    }

    @Transactional
    public Student editStudentName(Student student) {
        var studentToUpd = findStudentById(student.getId());
        studentToUpd.setName(student.getName());
        log.info("Updating name of student with id {}", studentToUpd.getId());
        return studentRepository.save(studentToUpd);
    }

    @Transactional
    public Student editStudentPhoneNumber(Student student) {
        var studentToUpd = findStudentById(student.getId());
        studentToUpd.setPhoneNumber(student.getPhoneNumber());
        log.info("Updating phone number of student with id {}", studentToUpd.getId());
        return studentRepository.save(studentToUpd);
    }

    @Transactional
    public Student editStudentEmail(Student student) {
        var studentToUpd = findStudentById(student.getId());
        studentToUpd.setEmail(student.getEmail());
        log.info("Updating email of student with id {}", studentToUpd.getId());
        return studentRepository.save(studentToUpd);
    }

    @Transactional
    public Student editStudentStatus(Student student) {
        var studentToUpd = findStudentById(student.getId());
        studentToUpd.setActive(student.isActive());
        log.info("Updating status of student with id {} to active={}", studentToUpd.getId(), studentToUpd.isActive());
        return studentRepository.save(studentToUpd);
    }


    @Transactional
    public void deleteStudentById(Long studentId) {
        if (!studentRepository.existsById(studentId)) {
            log.warn("Cannot delete, student with id {} not found", studentId);
            throw new StudentNotFoundException(studentId);
        }
        studentRepository.deleteById(studentId);
        log.info("Student with id {} deleted", studentId);
    }

    public Page<Student> findAllStudentsByPage(int page, int size) {
        log.debug("Fetching students page {} with size {}", page, size);
        return studentRepository.findAll(PageRequest.of(page, size));
    }

    @Transactional
    public Student editStudent(Student student) {
        var studentToUpd = findStudentById(student.getId());
        studentToUpd.setName(student.getName());
        studentToUpd.setLastName(student.getLastName());
        studentToUpd.setMiddleName(student.getMiddleName());
        studentToUpd.setDateBirth(student.getDateBirth());
        studentToUpd.setGender(student.getGender());
        studentToUpd.setGroupName(student.getGroupName());
        studentToUpd.setCourseNumber(student.getCourseNumber());
        studentToUpd.setPhoneNumber(student.getPhoneNumber());
        studentToUpd.setEmail(student.getEmail());
        studentToUpd.setEnrollmentDate(student.getEnrollmentDate());
        studentToUpd.setActive(student.isActive());
        log.info("Updating student with id {}", studentToUpd.getId());
        return studentRepository.save(studentToUpd);
    }
}
