package kg.isagulova.to_do_app.security;

import kg.isagulova.to_do_app.entity.User;
import kg.isagulova.to_do_app.repo.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

/*
 MyUserDetailsService — сервис для интеграции нашей модели User с Spring Security.
 Реализует UserDetailsService, чтобы Spring Security мог загружать данные пользователя при аутентификации.
 Основные функции:
 1. loadUserByUsername(String email) — ищет пользователя в базе данных по email.
    Если пользователь найден, возвращает объект UserDetails с email, паролем и ролью.
    Если пользователь не найден, выбрасывает UsernameNotFoundException.
 Используется JwtAuthenticationFilter и Spring Security для проверки авторизации и аутентификации.
*/

@Service
@RequiredArgsConstructor
public class MyUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        return org.springframework.security.core.userdetails.User.builder()
                .username(user.getEmail())
                .password(user.getPassword())
                .roles(user.getRole())
                .build();
    }
}
