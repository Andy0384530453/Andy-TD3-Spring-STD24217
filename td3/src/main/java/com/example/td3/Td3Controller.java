package com.example.td3;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
@RestController
public class Td3Controller {

    private List<Students> students = new ArrayList<>();

    @GetMapping("/welcome")
        public ResponseEntity<String> afficher(@RequestParam(required = false) String name) {
            if (name == null || name.equals("")) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body("Le parametre 'name' est manquant ou vide");
            }
            return ResponseEntity.status(HttpStatus.OK)
                    .body("welcome " + name);
        }

        @PostMapping("/students")
        public ResponseEntity<List<Students>> post(@RequestBody Students s) {
            try {
                for (Students st : students) {
                    if (st.getReference().equals(s.getReference())) {
                        throw new RuntimeException("student already exists");
                    }
                }
                students.add(s);
                return ResponseEntity.status(HttpStatus.CREATED).body(students);
            } catch (Exception e) {
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
            }
        }


        @GetMapping("/students")
        public ResponseEntity<?> getStudents(@RequestHeader(value = "Accept", required = false) String accept) {
            try {
                if (accept == null) {
                    return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                            .body("Header 'Accept' manquant");
                }

                if (!accept.equals("text/plain") && !accept.equals("application/json")) {
                    return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED)
                            .body("Format non supporte seul text/plain ou application/json sont accepte");
                }

                if (accept.equals("text/plain")) {

                    List<String> names = new ArrayList<>();
                    for (Students s : students) {
                        names.add(s.getFirstName());
                    }
                    return ResponseEntity.status(HttpStatus.OK).body(names);
                } else {

                    return ResponseEntity.status(HttpStatus.OK).body(students);
                }

            } catch (Exception e) {
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
            }
        }
    }

