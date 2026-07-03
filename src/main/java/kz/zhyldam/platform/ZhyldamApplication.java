package kz.zhyldam.platform; // объявляет пакет, в котором находится этот Java-файл

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication // применяет аннотацию @SpringBootApplication к следующему элементу
/**
 * ZhyldamApplication — класс, отвечающий за соответствующую часть бизнес-логики приложения.
 */
public class ZhyldamApplication { // объявляет класс и открывает его область ответственности

	public static void main(String[] args) { // открывает тело метода, конструктора или управляющего блока
		SpringApplication.run(ZhyldamApplication.class, args); // выполняет инструкцию и завершает ее точкой с запятой
	} // закрывает текущий блок кода

} // закрывает текущий блок кода
