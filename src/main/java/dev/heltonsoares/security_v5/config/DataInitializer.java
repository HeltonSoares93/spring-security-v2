package dev.heltonsoares.security_v5.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import dev.heltonsoares.security_v5.models.User;
import dev.heltonsoares.security_v5.repositories.UserRepository;

@Configuration
public class DataInitializer {

  @Bean
  CommandLineRunner initDataBase(UserRepository userRepository, PasswordEncoder passwordEncoder) {
    return args -> {
      User user = new User();
      user.setUsername("adm");
      String userPassword = passwordEncoder.encode("adm123");
      user.setPassword(userPassword);
      user.setRole("ADMIN");
      userRepository.save(user);

      System.out.println("Usuário cadastrado com hash: " + userPassword);
    };
  }

}
