package kg.isagulova.to_do_app.dto;

import lombok.*;
/*
 RegistrationRequest — DTO-объект для запроса регистрации нового пользователя. Содержит:
 - email — уникальный email, по которому идентифицируется пользователь,
 - password — пароль, который будет хэшироваться и сохраняться в БД.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegistrationRequest {
    private String email;
    private String password;
}
