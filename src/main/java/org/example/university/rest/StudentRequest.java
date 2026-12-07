package org.example.university.rest;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import org.example.university.entity.Gender;
import org.example.university.entity.Student;

import java.time.LocalDate;

public record StudentRequest(

        @NotBlank
        @Size(max = 16)
        String name,

        @NotBlank
        @Size(max = 16)
        String lastName,

        @Size(max = 16)
        String middleName,

        @NotNull
        @Past
        LocalDate dateBirth,

        @NotNull
        Gender gender,

        @NotBlank
        @Size(max = 16)
        String groupName,

        @NotNull
        @Positive
        Integer courseNumber,

        @NotBlank
        @Size(max = 16)
        String phoneNumber,

        @Email
        @Size(max = 16)
        String email,

        @NotNull
        @PastOrPresent
        LocalDate enrollmentDate,

        boolean isActive
) {

    public Student toEntity() {
        return toEntity(null);
    }

    public Student toEntity(Long id) {
        var student = new Student();
        student.setId(id);
        student.setName(name);
        student.setLastName(lastName);
        student.setMiddleName(middleName);
        student.setDateBirth(dateBirth);
        student.setGender(gender);
        student.setGroupName(groupName);
        student.setCourseNumber(courseNumber);
        student.setPhoneNumber(phoneNumber);
        student.setEmail(email);
        student.setEnrollmentDate(enrollmentDate);
        student.setActive(isActive);
        return student;
    }
}
