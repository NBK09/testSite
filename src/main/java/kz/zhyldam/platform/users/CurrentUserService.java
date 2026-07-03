package kz.zhyldam.platform.users; // объявляет пакет, в котором находится этот Java-файл

import kz.zhyldam.platform.common.exception.UserNotFoundException;
import kz.zhyldam.platform.users.model.AppUser;
import kz.zhyldam.platform.users.repository.AppUserRepository;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service // применяет аннотацию @Service к следующему элементу
@Transactional(readOnly = true) // применяет аннотацию @Transactional к следующему элементу
/**
 * CurrentUserService — класс, отвечающий за соответствующую часть бизнес-логики приложения.
 */
public class CurrentUserService { // объявляет класс и открывает его область ответственности

    private final AppUserRepository userRepository; // объявляет неизменяемую зависимость или поле класса

    public CurrentUserService(AppUserRepository userRepository) { // открывает тело метода, конструктора или управляющего блока
        this.userRepository = userRepository; // выполняет присваивание или настройку значения
    } // закрывает текущий блок кода

    public AppUser getCurrentUser(Jwt jwt) { // открывает тело метода, конструктора или управляющего блока
        String email = jwt.getSubject(); // создает локальную переменную и присваивает ей значение

        return userRepository.findByEmail(email) // возвращает результат из метода
                .orElseThrow(() -> new UserNotFoundException(email)); // выполняет инструкцию и завершает ее точкой с запятой
    } // закрывает текущий блок кода
} // закрывает текущий блок кода
