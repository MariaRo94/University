package org.example.university.service;

import org.example.university.entity.Gender;
import org.example.university.entity.Teacher;
import org.example.university.exceptions.TeacherNotFoundException;
import org.example.university.kafka.TeacherEvent;
import org.example.university.kafka.TeacherEventPublisher;
import org.example.university.repository.TeacherRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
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
class TeacherServiceTest {

    @Mock
    private TeacherRepository teacherRepository;

    @Mock
    private TeacherEventPublisher teacherEventPublisher;

    @InjectMocks
    private TeacherService teacherService;

    private Teacher teacher(Long id, String lastName) {
        var teacher = new Teacher();
        teacher.setId(id);
        teacher.setFirstName("Ольга");
        teacher.setLastName(lastName);
        teacher.setMiddleName("Сергеевна");
        teacher.setBirthDate(LocalDate.of(1980, 3, 14));
        teacher.setGender(Gender.FEMALE);
        return teacher;
    }

    @Test
    void getAllTeachersByPage_returnsPageFromRepository() {
        var page = new PageImpl<>(List.of(teacher(1L, "Петрова")));
        when(teacherRepository.findAll(PageRequest.of(0, 20))).thenReturn(page);

        var result = teacherService.getAllTeachersByPage(0, 20);

        assertThat(result.getContent()).hasSize(1);
        assertThat(result.getTotalElements()).isEqualTo(1);
    }

    @Test
    void addTeacher_savesAndReturnsTeacher() {
        var teacher = teacher(null, "Петрова");
        var saved = teacher(1L, "Петрова");
        when(teacherRepository.save(teacher)).thenReturn(saved);

        var result = teacherService.addTeacher(teacher);

        assertThat(result).isSameAs(saved);
        verify(teacherRepository).save(teacher);
        verify(teacherEventPublisher).publish(argThat(event ->
                event.teacherId().equals(1L) && event.eventType() == TeacherEvent.EventType.CREATED));
    }

    @Test
    void findTeacherById_returnsTeacher_whenExists() {
        var teacher = teacher(1L, "Петрова");
        when(teacherRepository.findById(1L)).thenReturn(Optional.of(teacher));

        var result = teacherService.findTeacherById(1L);

        assertThat(result).isSameAs(teacher);
    }

    @Test
    void findTeacherById_throws_whenNotFound() {
        when(teacherRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> teacherService.findTeacherById(99L))
                .isInstanceOf(TeacherNotFoundException.class)
                .hasMessage("Teacher with id 99 not found");
    }

    @Test
    void editTeacher_savesTeacherWithNewLastName() {
        var stored = teacher(1L, "Петрова");
        var changes = teacher(1L, "Новикова");
        when(teacherRepository.findById(1L)).thenReturn(Optional.of(stored));
        when(teacherRepository.save(any(Teacher.class))).thenAnswer(invocation -> invocation.getArgument(0));

        var result = teacherService.editTeacher(1L, changes);

        ArgumentCaptor<Teacher> captor = ArgumentCaptor.forClass(Teacher.class);
        verify(teacherRepository).save(captor.capture());
        assertThat(captor.getValue().getId()).isEqualTo(1L);
        assertThat(captor.getValue().getLastName()).isEqualTo("Новикова");
        assertThat(result.getLastName()).isEqualTo("Новикова");
    }

    @Test
    void editTeacher_throws_andDoesNotSave_whenNotFound() {
        when(teacherRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> teacherService.editTeacher(99L, teacher(99L, "Новикова")))
                .isInstanceOf(TeacherNotFoundException.class);

        verify(teacherRepository, never()).save(any(Teacher.class));
    }

    @Test
    void deleteTeacher_deletes_whenExists() {
        when(teacherRepository.existsById(1L)).thenReturn(true);

        teacherService.deleteTeacher(1L);

        verify(teacherRepository).deleteById(1L);
        verify(teacherEventPublisher).publish(argThat(event ->
                event.teacherId().equals(1L) && event.eventType() == TeacherEvent.EventType.DELETED));
    }

    @Test
    void deleteTeacher_throws_andDoesNotDelete_whenNotFound() {
        when(teacherRepository.existsById(99L)).thenReturn(false);

        assertThatThrownBy(() -> teacherService.deleteTeacher(99L))
                .isInstanceOf(TeacherNotFoundException.class);

        verify(teacherRepository, never()).deleteById(99L);
        verify(teacherEventPublisher, never()).publish(any(TeacherEvent.class));
    }
}
