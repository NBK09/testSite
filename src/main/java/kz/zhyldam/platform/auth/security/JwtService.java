package kz.zhyldam.platform.auth.security; // объявляет пакет, в котором находится этот Java-файл

import kz.zhyldam.platform.users.model.AppUser;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.*;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

@Service // применяет аннотацию @Service к следующему элементу
/**
 * JwtService — класс, отвечающий за соответствующую часть бизнес-логики приложения.
 */
public class JwtService { // объявляет класс и открывает его область ответственности

    private final JwtEncoder jwtEncoder; // объявляет неизменяемую зависимость или поле класса
    private final long expirationMinutes; // объявляет неизменяемую зависимость или поле класса

    public JwtService( // объявляет поле, метод или вложенный элемент класса
            JwtEncoder jwtEncoder, // задает очередной аргумент или элемент списка
            @Value("${security.jwt.expiration-minutes}") long expirationMinutes // применяет аннотацию @Value к следующему элементу
    ) { // открывает область видимости элемента
        this.jwtEncoder = jwtEncoder; // выполняет присваивание или настройку значения
        this.expirationMinutes = expirationMinutes; // выполняет присваивание или настройку значения
    } // закрывает текущий блок кода

    public String generateToken(AppUser user) { // открывает тело метода, конструктора или управляющего блока
        Instant now = Instant.now(); // создает локальную переменную и присваивает ей значение

        JwtClaimsSet claims = JwtClaimsSet.builder() // создает локальную переменную и присваивает ей значение
                .issuer("mini-tech-store") // продолжает вызов метода или объявление параметров
                .subject(user.getEmail()) // продолжает вызов метода или объявление параметров
                .issuedAt(now) // продолжает вызов метода или объявление параметров
                .expiresAt(now.plus(expirationMinutes, ChronoUnit.MINUTES)) // продолжает вызов метода или объявление параметров
                .claim("userId", user.getId()) // продолжает вызов метода или объявление параметров
                .claim("role", user.getRole().name()) // продолжает вызов метода или объявление параметров
                .build(); // выполняет инструкцию и завершает ее точкой с запятой

        JwsHeader header = JwsHeader.with(MacAlgorithm.HS256).build(); // создает локальную переменную и присваивает ей значение

        return jwtEncoder // возвращает результат из метода
                .encode(JwtEncoderParameters.from(header, claims)) // продолжает вызов метода или объявление параметров
                .getTokenValue(); // выполняет инструкцию и завершает ее точкой с запятой
    } // закрывает текущий блок кода
} // закрывает текущий блок кода
