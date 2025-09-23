package kg.isagulova.to_do_app.dto;

import lombok.*;
/*
 AuthenticationResponse — DTO-объект для ответа после успешной
 регистрации или авторизации. Содержит:
 - token — JWT-токен для доступа к защищённым эндпоинтам,
 - email — email авторизованного пользователя.
 */

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuthenticationResponse {
    private String token;
    private String email;
}
