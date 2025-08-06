package intelleon.example.demo.seed;

import intelleon.example.demo.entity.User;
import  intelleon.example.demo.repository.UserRepository;

import java.util.Arrays;
import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("seed")  // Only runs if the 'seed' profile is active
public class SeedRunner implements CommandLineRunner {

    private final UserRepository userRepository;

    public SeedRunner(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public void run(String... args) {
        List<User> users = Arrays.asList(
           new User("seed-user1", "seed1@example.com"),
            new User("seed-user2", "seed2@example.com"),
            new User("seed-user3", "seed3@example.com"),
            new User("seed-user4", "seed4@example.com")
        );
        userRepository.saveAll(users);
         System.out.println("Seed data inserted successfully!");
    }
}