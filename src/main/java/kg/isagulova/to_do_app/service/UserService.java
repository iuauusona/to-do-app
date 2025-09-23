package kg.isagulova.to_do_app.service;

import kg.isagulova.to_do_app.dto.*;
import kg.isagulova.to_do_app.entity.User;
import kg.isagulova.to_do_app.repo.UserRepository;
import kg.isagulova.to_do_app.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

/*
UserService — сервисный класс для управления пользователями и аутентификацией.

Основные функции и методы:

1. register(RegistrationRequest request)
   - Регистрация нового пользователя.
   - Проверяет, что email ещё не зарегистрирован.
   - Хэширует пароль с помощью BCryptPasswordEncoder.
   - Устанавливает роль пользователя (по умолчанию "USER").
   - Сохраняет пользователя в базе данных через UserRepository.
   - Генерирует JWT-токен для нового пользователя.
   - Возвращает AuthenticationResponse с токеном и email.

2. login(LoginRequest request)
   - Авторизация существующего пользователя.
   - Находит пользователя по email.
   - Проверяет соответствие пароля с сохранённым хэшом.
   - Генерирует JWT-токен при успешной авторизации.
   - Возвращает AuthenticationResponse с токеном и email.

Ключевое:
- Обеспечивает регистрацию и вход через email и пароль.
- Использует JwtService для генерации токенов.
- Использует BCryptPasswordEncoder для безопасного хранения паролей.
- Методы выбрасывают RuntimeException при ошибках (например, email уже существует или неверный пароль).
*/

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    // Регистрация
    public AuthenticationResponse register(RegistrationRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email уже используется");
        }

        User user = User.builder()
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role("USER")
                .build();

        userRepository.save(user);

        String token = jwtService.generateToken(user.getEmail());
        return AuthenticationResponse.builder()
                .token(token)
                .email(user.getEmail())
                .build();
    }

    // Логин
    public AuthenticationResponse login(LoginRequest request) {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Пользователь не найден"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Неверный пароль");
        }

        String token = jwtService.generateToken(user.getEmail());
        return AuthenticationResponse.builder()
                .token(token)
                .email(user.getEmail())
                .build();
    }
}
