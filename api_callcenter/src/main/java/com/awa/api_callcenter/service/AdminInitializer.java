package com.awa.api_callcenter.service;

import com.awa.api_callcenter.entity.User;
import com.awa.api_callcenter.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class AdminInitializer implements CommandLineRunner {

    @Autowired private UserRepository userRepo;
    @Autowired private PasswordEncoder encoder;

    @Override
    public void run(String... args) {
        if (userRepo.count() == 0) {
            // ADMIN
            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword(encoder.encode("admin123"));
            admin.setRole("ADMIN");
            userRepo.save(admin);

            // USER NORMAL
            User user = new User();
            user.setUsername("user");
            user.setPassword(encoder.encode("user123"));
            user.setRole("USER");
            userRepo.save(user);

            System.out.println("Utilisateurs créés : admin/admin123 | user/user123");
        }
    }
}