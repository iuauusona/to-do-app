package kg.isagulova.to_do_app.dto;

import lombok.*;
/*
 LoginRequest — DTO-объект для запроса авторизации. Содержит:
 - email — email пользователя,
 - password — пароль в открытом виде, который сравнивается с хэшем в БД.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoginRequest {
    private String email;
    private String password;
}
