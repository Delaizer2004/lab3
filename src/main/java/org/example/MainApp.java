package org.example;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;
import org.example.service.UniversityService;

public class MainApp {

    public static void main(String[] args) {

        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        UniversityService service = context.getBean(UniversityService.class);

        System.out.println("\n--- START LESSON ---");
        service.startLesson();

        System.out.println("\n--- GET NAME ---");
        service.getUniversityName();

        System.out.println("\n--- THROW ERROR ---");
        try {
            service.throwError();
        } catch (Exception ignored) {}

        context.close();
    }
}

