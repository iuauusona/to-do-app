package kg.isagulova.to_do_app.controller;

import kg.isagulova.to_do_app.dto.*;
import kg.isagulova.to_do_app.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

/*
 AuthController — REST-контроллер для управления аутентификацией пользователей.
 Содержит эндпоинты для регистрации (/register) и входа в систему (/login).
 При регистрации новый пользователь сохраняется в БД с ролью USER,
 пароль хэшируется, а в ответ выдается JWT-токен.
 При логине проверяются email и пароль, и в случае успеха возвращается JWT-токен.
 */

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Tag(name = "Users", description = "Аутентификация и управление пользователями")
public class AuthController {

    private final UserService userService;

    @PostMapping("/register")
    @Operation(
            summary = "Регистрация пользователя",
            description = "Создаёт нового пользователя с ролью USER. Пароль автоматически хэшируется. В ответ возвращается JWT-токен."
    )
    public AuthenticationResponse register(@RequestBody RegistrationRequest request) {
        return userService.register(request);
    }

    @PostMapping("/login")
    @Operation(
            summary = "Авторизация пользователя",
            description = "Проверяет email и пароль пользователя. В случае успеха возвращает JWT-токен для работы с защищёнными эндпоинтами."
    )
    public AuthenticationResponse login(@RequestBody LoginRequest request) {
        return userService.login(request);
    }
}
