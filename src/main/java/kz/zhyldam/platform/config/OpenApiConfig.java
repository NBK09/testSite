package kz.zhyldam.platform.config; // объявляет пакет, в котором находится этот Java-файл

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration // применяет аннотацию @Configuration к следующему элементу
/**
 * OpenApiConfig — класс, отвечающий за соответствующую часть бизнес-логики приложения.
 */
public class OpenApiConfig { // объявляет класс и открывает его область ответственности

    public static final String BEARER_AUTH = "bearerAuth"; // объявляет поле, метод или вложенный элемент класса

    @Bean // применяет аннотацию @Bean к следующему элементу
    public OpenAPI techStoreOpenAPI() { // открывает тело метода, конструктора или управляющего блока
        return new OpenAPI() // возвращает результат из метода
                .servers(List.of( // содержит часть объявления или выражения Java-кода
                        new Server() // продолжает вызов метода или объявление параметров
                                .url("http://localhost:8080 ")
                                .description("Current server"))) // продолжает вызов метода или объявление параметров
                .info(new Info() // продолжает вызов метода или объявление параметров
                        .title("Mini Tech Store API") // продолжает вызов метода или объявление параметров
                        .description("Backend API for mini tech store pet project") // продолжает вызов метода или объявление параметров
                        .version("v1.0.0") // продолжает вызов метода или объявление параметров
                        .contact(new Contact() // продолжает вызов метода или объявление параметров
                                .name("Beslan") // продолжает вызов метода или объявление параметров
                                .email("vidnat76@gmail.com")) // продолжает вызов метода или объявление параметров
                        .license(new License() // продолжает вызов метода или объявление параметров
                                .name("Private learning project"))) // продолжает вызов метода или объявление параметров
                .components(new Components() // продолжает вызов метода или объявление параметров
                        .addSecuritySchemes( // содержит часть объявления или выражения Java-кода
                                BEARER_AUTH, // задает очередной аргумент или элемент списка
                                new SecurityScheme() // продолжает вызов метода или объявление параметров
                                        .name(BEARER_AUTH) // продолжает вызов метода или объявление параметров
                                        .type(SecurityScheme.Type.HTTP) // продолжает вызов метода или объявление параметров
                                        .scheme("bearer") // продолжает вызов метода или объявление параметров
                                        .bearerFormat("JWT") // продолжает вызов метода или объявление параметров
                        )); // выполняет инструкцию и завершает ее точкой с запятой
    } // закрывает текущий блок кода
} // закрывает текущий блок кода
