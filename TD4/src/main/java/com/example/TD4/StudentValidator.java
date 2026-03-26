package com.example.TD4;

import java.util.List;

public class StudentValidator {

    public static void validate(List<Student> students) {
        if (students == null || students.isEmpty()) {
            throw new BadRequestException("error please complete");
        }

        for (Student s : students) {
            if (s.getReference() == null || s.getReference().isBlank()) {
                throw new BadRequestException("Reference cannot be null or empty");
            }
            if (s.getFirstName() == null || s.getFirstName().isBlank()) {
                throw new BadRequestException("FirstName cannot be null or empty");
            }
            if (s.getLastName() == null || s.getLastName().isBlank()) {
                throw new BadRequestException("LastName cannot be null or empty");
            }
        }
    }
}