package com.fsd20.feedback;
import com.fsd20.feedback.model.AppUser; import com.fsd20.feedback.repo.UserRepository; import org.springframework.boot.SpringApplication; import org.springframework.boot.autoconfigure.SpringBootApplication; import org.springframework.boot.CommandLineRunner; import org.springframework.context.annotation.Bean; import org.springframework.security.crypto.password.PasswordEncoder;
@SpringBootApplication public class FeedbackApplication {
 public static void main(String[] args){SpringApplication.run(FeedbackApplication.class,args);}
 @Bean CommandLineRunner seedAdmin(UserRepository users, PasswordEncoder encoder, org.springframework.core.env.Environment env){return args->{String email=env.getProperty("app.admin.email","admin@fsd20.local"); if(users.findByEmail(email).isEmpty()){AppUser u=new AppUser();u.setName("System Administrator");u.setEmail(email);u.setPassword(encoder.encode(env.getProperty("app.admin.password","ChangeMe123!")));u.setRole("ADMIN");u.setCreatedAt(java.time.Instant.now());users.save(u);}};}
}
