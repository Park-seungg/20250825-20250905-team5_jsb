package com.team5_jsb.global.jpa.initData;

import com.team5_jsb.domain.question.question.service.QuestionService;
import com.team5_jsb.domain.user.user.service.UserService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
@Profile("!prod")
public class NotProd {

    @Bean
    CommandLineRunner initData(UserService userService, QuestionService questionService) {
        return args -> {
            try {
                // Check if admin user exists
                if (userService.getUser("admin") == null) {
                    userService.create("admin", "admin@mail.com", "1234");
                }
                // Check if regular user exists
                if (userService.getUser("user") == null) {
                    userService.create("user", "user@mail.com", "1234");
                }

                // Only create test questions if they don't exist yet
                if (questionService.getList("").isEmpty()) {
                    questionService.create("sbb가 무엇인가요?", "sbb에 대해 알고 싶습니다.", userService.getUser("admin"));
                    questionService.create("스프링부트 모델 질문입니다", "id is automatically generated?", userService.getUser("user"));
                }
            } catch (Exception e) {
                // Log the error but don't fail the application startup
                System.err.println("Error initializing test data: " + e.getMessage());
            }
        };
    }
}