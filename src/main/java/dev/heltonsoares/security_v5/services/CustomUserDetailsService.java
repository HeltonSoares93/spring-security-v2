package dev.heltonsoares.security_v5.services;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import dev.heltonsoares.security_v5.models.User;
import dev.heltonsoares.security_v5.repositories.UserRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService {

  private UserRepository userRepository;

  public CustomUserDetailsService(UserRepository userRepository) {
    this.userRepository = userRepository;
  }

  @Override
  public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
    User findUserInDataBase = userRepository.findByUsername(username)
        .orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado."));

    return org.springframework.security.core.userdetails.User.builder()
        .username(findUserInDataBase.getUsername())
        .password(findUserInDataBase.getPassword())
        .roles(findUserInDataBase.getRole())
        .build();
  }

}
