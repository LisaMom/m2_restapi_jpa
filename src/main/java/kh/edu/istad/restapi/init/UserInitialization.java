package kh.edu.istad.restapi.init;

import jakarta.annotation.PostConstruct;
import kh.edu.istad.restapi.model.User;
import kh.edu.istad.restapi.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Slf4j
@RequiredArgsConstructor
public class UserInitialization {

    private final UserRepository userRepository;

    @PostConstruct
    void init() {
        log.info("Initializing user data...");

        if (userRepository.count() > 0) {
            log.info("Users already exist, skipping initialization.");
            return;
        }

        // Create first user
        User user1 = new User();
        user1.setName("Administrator"); // Fixed
        user1.setUsername("admin");
        user1.setPassword("admin123");
        user1.setEmail("admin@istad.edu.kh");
        user1.setIsActive(true);

        // Create second user
        User user2 = new User();
        user2.setName("Student"); // Fixed
        user2.setUsername("student");
        user2.setPassword("student123");
        user2.setEmail("student@istad.edu.kh");
        user2.setIsActive(true);

//        create third user
        User user3 = new User();
        user3.setName("Teacher"); // Fixed
        user3.setUsername("teacher");
        user3.setPassword("teacher123");
        user3.setEmail("teacher@istad.edu.kh");
        user3.setIsActive(true);

        // Save to database
        userRepository.saveAll(List.of(user1, user2, user3));

        log.info("User data initialized successfully.");
    }
}