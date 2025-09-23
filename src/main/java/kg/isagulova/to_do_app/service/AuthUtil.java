package kg.isagulova.to_do_app.service;

import kg.isagulova.to_do_app.entity.User;
import kg.isagulova.to_do_app.repo.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

/*
AuthUtil — сервисный класс для работы с текущим аутентифицированным пользователем.

Методы и назначение:

1. getCurrentUser()
   - Получает объект Authentication из SecurityContext (Spring Security).
   - Извлекает email пользователя из JWT (через auth.getName()).
   - Ищет пользователя в базе данных по email через UserRepository.
   - Если пользователь найден, возвращает объект User.
   - Если не найден, выбрасывает RuntimeException с сообщением "Пользователь не найден".

Используется для того, чтобы получать данные текущего авторизованного пользователя
в любом сервисе или контроллере без необходимости передавать его явно.
*/

@Service
@RequiredArgsConstructor
public class AuthUtil {

    private final UserRepository userRepository;

    public User getCurrentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = auth.getName(); // email пользователя из JWT
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Пользователь не найден"));
    }
}
