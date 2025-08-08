package com.example.security;

import com.example.security.entity.User;
import com.example.security.repo.UserRepo;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class AuthenticationUserInit {

    @Bean
    public CommandLineRunner commandLineRunner(UserRepo userRepo, PasswordEncoder passwordEncoder) {
        return args -> {
            if(userRepo.findByUserName("jaga").isEmpty()) {
                final User user = new User();
                user.setUserName("jaga");
                user.setRole("ROLE_ADMIN");
                user.setPassword(passwordEncoder.encode("123456"));

                userRepo.save(user);
            }
        };
    }
}
