package org.example.university.service;

import org.example.university.entity.Gender;
import org.example.university.entity.Student;
import org.example.university.exceptions.StudentNotFoundException;
import org.example.university.kafka.StudentEvent;
import org.example.university.kafka.StudentEventPublisher;
import org.example.university.repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private StudentRepository studentRepository;

    @Mock
    private StudentEventPublisher studentEventPublisher;

    @InjectMocks
    private StudentService studentService;

    private Student student(Long id, String name) {
        var student = new Student();
        student.setId(id);
        student.setName(name);
        student.setLastName("Иванов");
        student.setMiddleName("Иванович");
        student.setDateBirth(LocalDate.of(2003, 5, 12));
        student.setGender(Gender.MALE);
        student.setGroupName("ИВТ-101");
        student.setCourseNumber(1);
        student.setPhoneNumber("+79000000001");
        student.setEmail("ivanov@mail.ru");
        student.setEnrollmentDate(LocalDate.of(2024, 9, 1));
        student.setActive(true);
        return student;
    }

    @Test
    void addStudent_savesAndReturnsStudent() {
        var student = student(null, "Иван");
        var saved = student(1L, "Иван");
        when(studentRepository.save(student)).thenReturn(saved);

        var result = studentService.addStudent(student);

        assertThat(result).isSameAs(saved);
        verify(studentRepository).save(student);
        verify(studentEventPublisher).publish(argThat(event ->
                event.studentId().equals(1L) && event.eventType() == StudentEvent.EventType.CREATED));
    }

    @Test
    void findStudentById_returnsStudent_whenExists() {
        var student = student(1L, "Иван");
        when(studentRepository.findById(1L)).thenReturn(Optional.of(student));

        var result = studentService.findStudentById(1L);

        assertThat(result).isSameAs(student);
    }

    @Test
    void findStudentById_throws_whenNotFound() {
        when(studentRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> studentService.findStudentById(99L))
                .isInstanceOf(StudentNotFoundException.class)
                .hasMessage("Student with id 99 not found");
    }

    @Test
    void deleteStudentById_deletes_whenExists() {
        when(studentRepository.existsById(1L)).thenReturn(true);

        studentService.deleteStudentById(1L);

        verify(studentRepository).deleteById(1L);
        verify(studentEventPublisher).publish(argThat(event ->
                event.studentId().equals(1L) && event.eventType() == StudentEvent.EventType.DELETED));
    }

    @Test
    void deleteStudentById_throws_andDoesNotDelete_whenNotFound() {
        when(studentRepository.existsById(99L)).thenReturn(false);

        assertThatThrownBy(() -> studentService.deleteStudentById(99L))
                .isInstanceOf(StudentNotFoundException.class);

        verify(studentRepository, never()).deleteById(99L);
    }

    @Test
    void findAllStudentsByPage_returnsPageFromRepository() {
        var page = new PageImpl<>(List.of(student(1L, "Иван")));
        when(studentRepository.findAll(PageRequest.of(0, 20))).thenReturn(page);

        var result = studentService.findAllStudentsByPage(0, 20);

        assertThat(result.getContent()).hasSize(1);
        assertThat(result.getTotalElements()).isEqualTo(1);
    }

    @Test
    void editStudent_updatesEditableFields_andSaves() {
        var stored = student(1L, "Иван");
        var changes = student(1L, "Пётр");
        changes.setLastName("Петров");
        changes.setGroupName("ПИ-201");
        changes.setCourseNumber(2);
        changes.setPhoneNumber("+79000000099");
        changes.setEmail("petrov@mail.ru");
        changes.setEnrollmentDate(LocalDate.of(2025, 9, 1));
        changes.setActive(false);

        when(studentRepository.findById(1L)).thenReturn(Optional.of(stored));
        when(studentRepository.save(stored)).thenReturn(stored);

        var result = studentService.editStudent(changes);

        assertThat(result.getName()).isEqualTo("Пётр");
        assertThat(result.getLastName()).isEqualTo("Петров");
        assertThat(result.getGroupName()).isEqualTo("ПИ-201");
        assertThat(result.getCourseNumber()).isEqualTo(2);
        assertThat(result.getPhoneNumber()).isEqualTo("+79000000099");
        assertThat(result.getEmail()).isEqualTo("petrov@mail.ru");
        assertThat(result.getEnrollmentDate()).isEqualTo(LocalDate.of(2025, 9, 1));
        assertThat(result.isActive()).isFalse();
        verify(studentRepository).save(stored);
        verify(studentEventPublisher).publish(argThat(event ->
                event.studentId().equals(1L) && event.eventType() == StudentEvent.EventType.UPDATED));
    }

    @Test
    void editStudent_throws_andDoesNotSave_whenNotFound() {
        when(studentRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> studentService.editStudent(student(99L, "Иван")))
                .isInstanceOf(StudentNotFoundException.class);

        verify(studentRepository, never()).save(any(Student.class));
    }
}
