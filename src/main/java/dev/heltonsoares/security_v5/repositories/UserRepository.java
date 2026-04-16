package dev.heltonsoares.security_v5.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import dev.heltonsoares.security_v5.models.User;

public interface UserRepository extends JpaRepository<User, Long> {

  Optional<User> findByUsername(String username);
}
