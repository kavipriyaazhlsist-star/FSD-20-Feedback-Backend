 
package com.fsd20.feedback;

import com.fsd20.feedback.model.AppUser;
import com.fsd20.feedback.repo.UserRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.core.env.Environment;

import java.time.Instant;

@SpringBootApplication
public class FeedbackApplication {

    public static void main(String[] args) {
        SpringApplication.run(FeedbackApplication.class, args);
    }

    @Bean
    CommandLineRunner seedAdmin(
            UserRepository users,
            PasswordEncoder encoder,
            Environment env) {

        return args -> {
            String email = env.getProperty(
                    "app.admin.email", "admin@fsd20.local"
            ).trim().toLowerCase();

            String password = env.getProperty(
                    "app.admin.password", "ChangeMe123!"
            );

            AppUser admin = users.findByEmail(email)
                    .orElseGet(AppUser::new);

            boolean newAdmin = admin.getId() == null;

            admin.setName("System Administrator");
            admin.setEmail(email);
            admin.setPassword(encoder.encode(password));
            admin.setRole("ADMIN");

            if (newAdmin) {
                admin.setCreatedAt(Instant.now());
            }

            users.save(admin);

            System.out.println("ADMIN ACCOUNT READY: " + email);
        };
    }
}

