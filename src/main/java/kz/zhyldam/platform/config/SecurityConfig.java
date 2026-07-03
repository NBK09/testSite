package kz.zhyldam.platform.config; // объявляет пакет, в котором находится этот Java-файл

import com.nimbusds.jose.jwk.source.ImmutableSecret;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.*;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter;
import org.springframework.security.web.SecurityFilterChain;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;

@Configuration // применяет аннотацию @Configuration к следующему элементу
@EnableMethodSecurity // применяет аннотацию @EnableMethodSecurity к следующему элементу
/**
 * SecurityConfig — класс, отвечающий за соответствующую часть бизнес-логики приложения.
 */
public class SecurityConfig { // объявляет класс и открывает его область ответственности

    private static final String[] SWAGGER_WHITELIST = { // открывает область видимости элемента
            "/swagger-ui.html", // задает очередной аргумент или элемент списка
            "/swagger-ui/**", // задает очередной аргумент или элемент списка
            "/v3/api-docs/**" // содержит часть объявления или выражения Java-кода
    }; // закрывает блок и завершает выражение

    @Value("${security.jwt.secret}") // применяет аннотацию @Value к следующему элементу
    private String jwtSecret; // объявляет поле, метод или вложенный элемент класса

    @Bean // применяет аннотацию @Bean к следующему элементу
    public SecurityFilterChain securityFilterChain( // объявляет поле, метод или вложенный элемент класса
            HttpSecurity http, // задает очередной аргумент или элемент списка
            JwtAuthenticationConverter jwtAuthenticationConverter // содержит часть объявления или выражения Java-кода
    ) throws Exception { // открывает область видимости элемента
        return http // возвращает результат из метода
                .csrf(AbstractHttpConfigurer::disable) // продолжает вызов метода или объявление параметров

                .sessionManagement(session -> // содержит часть объявления или выражения Java-кода
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS) // продолжает вызов метода или объявление параметров
                ) // продолжает вызов метода или объявление параметров

                .authorizeHttpRequests(auth -> auth // содержит часть объявления или выражения Java-кода
                        .requestMatchers(SWAGGER_WHITELIST).permitAll() // продолжает вызов метода или объявление параметров

                        .requestMatchers("/api/auth/**").permitAll() // продолжает вызов метода или объявление параметров

                        .requestMatchers(HttpMethod.GET, "/api/products/**").permitAll() // продолжает вызов метода или объявление параметров

                        .requestMatchers(HttpMethod.POST, "/api/products/**").hasRole("ADMIN") // продолжает вызов метода или объявление параметров
                        .requestMatchers(HttpMethod.PUT, "/api/products/**").hasRole("ADMIN") // продолжает вызов метода или объявление параметров
                        .requestMatchers(HttpMethod.DELETE, "/api/products/**").hasRole("ADMIN") // продолжает вызов метода или объявление параметров
                        .requestMatchers( "/api/users/me").authenticated() // продолжает вызов метода или объявление параметров

                        .anyRequest().authenticated() // продолжает вызов метода или объявление параметров
                ) // продолжает вызов метода или объявление параметров

                .oauth2ResourceServer(oauth2 -> // содержит часть объявления или выражения Java-кода
                        oauth2.jwt(jwt -> // содержит часть объявления или выражения Java-кода
                                jwt.jwtAuthenticationConverter(jwtAuthenticationConverter) // продолжает вызов метода или объявление параметров
                        ) // продолжает вызов метода или объявление параметров
                ) // продолжает вызов метода или объявление параметров

                .build(); // выполняет инструкцию и завершает ее точкой с запятой
    } // закрывает текущий блок кода

    @Bean // применяет аннотацию @Bean к следующему элементу
    public PasswordEncoder passwordEncoder() { // открывает тело метода, конструктора или управляющего блока
        return new BCryptPasswordEncoder(); // возвращает результат из метода
    } // закрывает текущий блок кода

    @Bean // применяет аннотацию @Bean к следующему элементу
    public JwtEncoder jwtEncoder() { // открывает тело метода, конструктора или управляющего блока
        return new NimbusJwtEncoder(new ImmutableSecret<>(getSecretKey())); // возвращает результат из метода
    } // закрывает текущий блок кода

    @Bean // применяет аннотацию @Bean к следующему элементу
    public JwtDecoder jwtDecoder() { // открывает тело метода, конструктора или управляющего блока
        return NimbusJwtDecoder // возвращает результат из метода
                .withSecretKey(getSecretKey()) // продолжает вызов метода или объявление параметров
                .macAlgorithm(MacAlgorithm.HS256) // продолжает вызов метода или объявление параметров
                .build(); // выполняет инструкцию и завершает ее точкой с запятой
    } // закрывает текущий блок кода

    @Bean // применяет аннотацию @Bean к следующему элементу
    public JwtAuthenticationConverter jwtAuthenticationConverter() { // открывает тело метода, конструктора или управляющего блока
        JwtGrantedAuthoritiesConverter authoritiesConverter = // создает локальную переменную и присваивает ей значение
                new JwtGrantedAuthoritiesConverter(); // выполняет инструкцию и завершает ее точкой с запятой

        authoritiesConverter.setAuthoritiesClaimName("role"); // выполняет инструкцию и завершает ее точкой с запятой
        authoritiesConverter.setAuthorityPrefix("ROLE_"); // выполняет инструкцию и завершает ее точкой с запятой

        JwtAuthenticationConverter converter = new JwtAuthenticationConverter(); // создает локальную переменную и присваивает ей значение
        converter.setJwtGrantedAuthoritiesConverter(authoritiesConverter); // выполняет инструкцию и завершает ее точкой с запятой

        return converter; // возвращает результат из метода
    } // закрывает текущий блок кода

    private SecretKey getSecretKey() { // открывает тело метода, конструктора или управляющего блока
        return new SecretKeySpec( // возвращает результат из метода
                jwtSecret.getBytes(StandardCharsets.UTF_8), // задает очередной аргумент или элемент списка
                "HmacSHA256" // содержит часть объявления или выражения Java-кода
        ); // выполняет инструкцию и завершает ее точкой с запятой
    } // закрывает текущий блок кода
} // закрывает текущий блок кода
