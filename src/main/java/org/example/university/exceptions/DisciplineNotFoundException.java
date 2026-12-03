package org.example.university.exceptions;

public class DisciplineNotFoundException extends RuntimeException {
    public DisciplineNotFoundException(Long id) {
        super("Disciplin with id " + id + " not found");
    }
}
