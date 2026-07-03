package kz.zhyldam.platform.auth.service; // объявляет пакет, в котором находится этот Java-файл


import kz.zhyldam.platform.auth.exceptions.EmailAlreadyExistsException;
import kz.zhyldam.platform.auth.exceptions.InvalidCredentialsException;
import kz.zhyldam.platform.auth.security.JwtService;
import kz.zhyldam.platform.users.DTO.response.AuthResponse;
import kz.zhyldam.platform.users.DTO.request.LoginRequest;
import kz.zhyldam.platform.users.DTO.request.RegisterRequest;
import kz.zhyldam.platform.users.Role;
import kz.zhyldam.platform.users.model.AppUser;
import kz.zhyldam.platform.users.repository.AppUserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service // применяет аннотацию @Service к следующему элементу
@Transactional(readOnly = true) // применяет аннотацию @Transactional к следующему элементу
/**
 * AuthService — класс, отвечающий за соответствующую часть бизнес-логики приложения.
 */
public class AuthService { // объявляет класс и открывает его область ответственности

    private final AppUserRepository userRepository; // объявляет неизменяемую зависимость или поле класса
    private final PasswordEncoder passwordEncoder; // объявляет неизменяемую зависимость или поле класса
    private final JwtService jwtService; // объявляет неизменяемую зависимость или поле класса

    public AuthService( // объявляет поле, метод или вложенный элемент класса
            AppUserRepository userRepository, // задает очередной аргумент или элемент списка
            PasswordEncoder passwordEncoder, // задает очередной аргумент или элемент списка
            JwtService jwtService // содержит часть объявления или выражения Java-кода
    ) { // открывает область видимости элемента
        this.userRepository = userRepository; // выполняет присваивание или настройку значения
        this.passwordEncoder = passwordEncoder; // выполняет присваивание или настройку значения
        this.jwtService = jwtService; // выполняет присваивание или настройку значения
    } // закрывает текущий блок кода

    @Transactional // применяет аннотацию @Transactional к следующему элементу
    public AuthResponse register(RegisterRequest request) { // открывает тело метода, конструктора или управляющего блока
        String email = normalizeEmail(request.email()); // создает локальную переменную и присваивает ей значение

        if (userRepository.existsByEmail(email)) { // открывает тело метода, конструктора или управляющего блока
            throw new EmailAlreadyExistsException(email); // выбрасывает исключение с описанием ошибки
        } // закрывает текущий блок кода

        String passwordHash = passwordEncoder.encode(request.password()); // создает локальную переменную и присваивает ей значение

        AppUser user = new AppUser( // создает локальную переменную и присваивает ей значение
                email, // задает очередной аргумент или элемент списка
                passwordHash, // задает очередной аргумент или элемент списка
                Role.USER // содержит часть объявления или выражения Java-кода
        ); // выполняет инструкцию и завершает ее точкой с запятой

        AppUser savedUser = userRepository.save(user); // создает локальную переменную и присваивает ей значение

        String token = jwtService.generateToken(savedUser); // создает локальную переменную и присваивает ей значение

        return AuthResponse.bearer(token); // возвращает результат из метода
    } // закрывает текущий блок кода

    public AuthResponse login(LoginRequest request) { // открывает тело метода, конструктора или управляющего блока
        String email = normalizeEmail(request.email()); // создает локальную переменную и присваивает ей значение

        AppUser user = userRepository.findByEmail(email) // создает локальную переменную и присваивает ей значение
                .orElseThrow(InvalidCredentialsException::new); // выполняет инструкцию и завершает ее точкой с запятой

        boolean passwordMatches = passwordEncoder.matches( // выполняет присваивание или настройку значения
                request.password(), // задает очередной аргумент или элемент списка
                user.getPasswordHash() // продолжает вызов метода или объявление параметров
        ); // выполняет инструкцию и завершает ее точкой с запятой

        if (!passwordMatches || !user.isActive()) { // открывает тело метода, конструктора или управляющего блока
            throw new InvalidCredentialsException(); // выбрасывает исключение с описанием ошибки
        } // закрывает текущий блок кода

        String token = jwtService.generateToken(user); // создает локальную переменную и присваивает ей значение

        return AuthResponse.bearer(token); // возвращает результат из метода
    } // закрывает текущий блок кода

    private String normalizeEmail(String email) { // открывает тело метода, конструктора или управляющего блока
        return email.trim().toLowerCase(); // возвращает результат из метода
    } // закрывает текущий блок кода
} // закрывает текущий блок кода
