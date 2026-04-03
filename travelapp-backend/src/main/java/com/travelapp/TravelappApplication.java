package com.travelapp;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.travelapp.entity.Role;
import com.travelapp.entity.User;
import com.travelapp.repository.UserRepository;

@SpringBootApplication
public class TravelappApplication {

	public static void main(String[] args) {
		SpringApplication.run(TravelappApplication.class, args);
	}
	
    @Bean
    CommandLineRunner createAdmin(UserRepository userRepository, PasswordEncoder encoder) {
        return args -> {

            if(userRepository.findByEmail("admin@stayfinder.com").isEmpty()){

                User admin = new User();
                admin.setName("Admin");
                admin.setEmail("admin@stayfinder.com");
                admin.setPassword(encoder.encode("admin123"));
                admin.setRole(Role.ADMIN);

                userRepository.save(admin);
            }
        };
    }

}
