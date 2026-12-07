package org.example.university.service;

import org.example.university.entity.Discipline;
import org.example.university.exceptions.DisciplineNotFoundException;
import org.example.university.repository.DisciplineRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class DisciplineServiceTest {

    @Mock
    private DisciplineRepository disciplineRepository;

    @InjectMocks
    private DisciplineService disciplineService;

    private Discipline discipline(Long id, String name, String description) {
        var discipline = new Discipline();
        discipline.setId(id);
        discipline.setName(name);
        discipline.setDescription(description);
        return discipline;
    }

    @Test
    void getAllDisciplinesByPage_returnsPageFromRepository() {
        var page = new PageImpl<>(List.of(discipline(1L, "Математика", "Высшая математика")));
        when(disciplineRepository.findAll(PageRequest.of(0, 20))).thenReturn(page);

        var result = disciplineService.getAllDisciplinesByPage(0, 20);

        assertThat(result.getContent()).hasSize(1);
        assertThat(result.getTotalElements()).isEqualTo(1);
    }

    @Test
    void getDisciplineById_returnsDiscipline_whenExists() {
        var discipline = discipline(1L, "Математика", "Высшая математика");
        when(disciplineRepository.findById(1L)).thenReturn(Optional.of(discipline));

        var result = disciplineService.getDisciplineById(1L);

        assertThat(result).isSameAs(discipline);
    }

    @Test
    void getDisciplineById_throws_whenNotFound() {
        when(disciplineRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> disciplineService.getDisciplineById(99L))
                .isInstanceOf(DisciplineNotFoundException.class)
                .hasMessage("Disciplin with id 99 not found");
    }

    @Test
    void addDiscipline_savesAndReturnsDiscipline() {
        var discipline = discipline(null, "Физика", "Общая физика");
        var saved = discipline(3L, "Физика", "Общая физика");
        when(disciplineRepository.save(discipline)).thenReturn(saved);

        var result = disciplineService.addDiscipline(discipline);

        assertThat(result).isSameAs(saved);
        verify(disciplineRepository).save(discipline);
    }

    @Test
    void updateDiscipline_updatesNameAndDescription_andSaves() {
        var stored = discipline(1L, "Математика", "Высшая математика");
        var changes = discipline(1L, "Алгебра", "Линейная алгебра");
        when(disciplineRepository.findById(1L)).thenReturn(Optional.of(stored));
        when(disciplineRepository.save(stored)).thenReturn(stored);

        var result = disciplineService.updateDiscipline(changes);

        assertThat(result.getName()).isEqualTo("Алгебра");
        assertThat(result.getDescription()).isEqualTo("Линейная алгебра");
        verify(disciplineRepository).save(stored);
    }

    @Test
    void updateDiscipline_throws_andDoesNotSave_whenNotFound() {
        when(disciplineRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> disciplineService.updateDiscipline(discipline(99L, "Алгебра", null)))
                .isInstanceOf(DisciplineNotFoundException.class);

        verify(disciplineRepository, never()).save(any(Discipline.class));
    }

    @Test
    void deleteDiscipline_deletes_whenExists() {
        when(disciplineRepository.existsById(1L)).thenReturn(true);

        disciplineService.deleteDiscipline(1L);

        verify(disciplineRepository).deleteById(1L);
    }

    @Test
    void deleteDiscipline_throws_andDoesNotDelete_whenNotFound() {
        when(disciplineRepository.existsById(99L)).thenReturn(false);

        assertThatThrownBy(() -> disciplineService.deleteDiscipline(99L))
                .isInstanceOf(DisciplineNotFoundException.class);

        verify(disciplineRepository, never()).deleteById(99L);
    }
}
