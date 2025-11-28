package org.example.service;

import org.springframework.stereotype.Service;

@Service
public class UniversityService {

    public void startLesson() {
        System.out.println("Lesson started!");
    }

    public String getUniversityName() {
        return "National University";
    }

    public void throwError() {
        throw new RuntimeException("Unexpected error!");
    }
}

