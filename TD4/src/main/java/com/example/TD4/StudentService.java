package com.example.TD4;

import java.util.ArrayList;
import java.util.List;

public class StudentService {

    private final List<Student> studentsInMemory = new ArrayList<>();

    public List<Student> addNewStudents(List<Student> newStudents) {

        StudentValidator.validate(newStudents);

        studentsInMemory.addAll(newStudents);
        return new ArrayList<>(studentsInMemory);
    }
}