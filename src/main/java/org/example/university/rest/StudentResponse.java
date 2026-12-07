package org.example.university.rest;

import org.example.university.entity.Gender;
import org.example.university.entity.Student;

import java.time.LocalDate;

public record StudentResponse(
        Long id,
        String name,
        String lastName,
        String middleName,
        LocalDate dateBirth,
        Gender gender,
        String groupName,
        Integer courseNumber,
        String phoneNumber,
        String email,
        LocalDate enrollmentDate,
        boolean isActive
) {

    public static StudentResponse from(Student student) {
        return new StudentResponse(
                student.getId(),
                student.getName(),
                student.getLastName(),
                student.getMiddleName(),
                student.getDateBirth(),
                student.getGender(),
                student.getGroupName(),
                student.getCourseNumber(),
                student.getPhoneNumber(),
                student.getEmail(),
                student.getEnrollmentDate(),
                student.isActive()
        );
    }
}
