package kg.isagulova.to_do_app.security;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;

/*
 SecurityConfig — главный класс конфигурации безопасности Spring Security для проекта.
 Основные функции:
 1. securityFilterChain(HttpSecurity http) — настраивает цепочку фильтров безопасности:
    - Отключает CSRF (для REST API это нормально).
    - Разрешает свободный доступ к Swagger UI и OpenAPI (/v3/api-docs/**, /swagger-ui/** и т.д.).
    - Разрешает доступ к эндпоинтам аутентификации (/api/auth/**) без авторизации.
    - Все остальные запросы требуют авторизации (JWT).
    - Настраивает Stateless сессии (JWT не хранит состояние на сервере).
    - Добавляет JwtAuthenticationFilter перед стандартным фильтром UsernamePasswordAuthenticationFilter.
 2. passwordEncoder() — создаёт BCryptPasswordEncoder для хэширования паролей.
 3. authenticationManager(AuthenticationConfiguration config) — предоставляет AuthenticationManager,
    который используется для аутентификации пользователей в UserService.
*/

@Configuration
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthFilter;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        // Swagger + OpenAPI доступен всем
                        .requestMatchers(
                                "/v3/api-docs/**",
                                "/swagger-ui/**",
                                "/swagger-ui.html",
                                "/swagger-resources/**",
                                "/webjars/**"
                        ).permitAll()

                        // эндпоинты аутентификации доступны всем
                        .requestMatchers("/api/auth/**").permitAll()

                        // остальные требуют авторизации
                        .anyRequest().authenticated()
                )
                .sessionManagement(sess -> sess.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
}
