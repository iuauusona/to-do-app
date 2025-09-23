package kg.isagulova.to_do_app.security;
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/*
 SwaggerConfig — конфигурация OpenAPI (Swagger) для проекта ToDoApp.
 Основные функции:
 1. customOpenAPI() — создаёт объект OpenAPI, который настраивает документацию API:
    - info() — задаёт информацию о проекте: название, версию и описание.
    - addSecurityItem() — добавляет требование безопасности для всех эндпоинтов (Bearer JWT).
    - components() — настраивает схему безопасности:
        * Тип: HTTP Bearer
        * Формат токена: JWT
 Благодаря этой конфигурации:
 - Swagger UI знает, что для всех защищённых эндпоинтов нужно передавать JWT-токен.
 - В интерфейсе Swagger появится кнопка Authorize, где можно вставить токен для тестирования API.
 */

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        final String securitySchemeName = "bearerAuth";

        return new OpenAPI()
                .info(new Info()
                        .title("ToDo App API")
                        .version("1.0")
                        .description("REST API для управления задачами (To-Do List)"))
                .addSecurityItem(new SecurityRequirement().addList(securitySchemeName))
                .components(new Components()
                        .addSecuritySchemes(securitySchemeName,
                                new SecurityScheme()
                                        .name(securitySchemeName)
                                        .type(SecurityScheme.Type.HTTP)
                                        .scheme("bearer")
                                        .bearerFormat("JWT")));
    }
}
