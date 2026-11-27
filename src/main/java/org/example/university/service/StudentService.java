package org.example.university.service;
import lombok.RequiredArgsConstructor;
import org.example.university.entity.Student;
import org.example.university.repository.StudentRepository;
import org.springframework.stereotype.Service;



@Service
@RequiredArgsConstructor
public class StudentService {
    private final StudentRepository studentRepository;

    public void addStudent(Student student){
        studentRepository.save(student);
    }



}
