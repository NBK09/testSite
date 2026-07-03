package kz.zhyldam.platform.product.service; // объявляет пакет, в котором находится этот Java-файл


import kz.zhyldam.platform.common.exception.ProductNotFoundException;
import kz.zhyldam.platform.product.DTO.ProductCreateRequest;
import kz.zhyldam.platform.product.DTO.ProductResponse;
import kz.zhyldam.platform.product.DTO.ProductUpdateRequest;
import kz.zhyldam.platform.product.Product;
import kz.zhyldam.platform.product.ProductRepository;
import kz.zhyldam.platform.product.mappers.ProductMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service // применяет аннотацию @Service к следующему элементу
@Transactional(readOnly = true) // применяет аннотацию @Transactional к следующему элементу
/**
 * ProductService — класс, отвечающий за соответствующую часть бизнес-логики приложения.
 */
public class ProductService { // объявляет класс и открывает его область ответственности

    private final ProductRepository productRepository; // объявляет неизменяемую зависимость или поле класса
    private final ProductMapper productMapper; // объявляет неизменяемую зависимость или поле класса

    public ProductService( // объявляет поле, метод или вложенный элемент класса
            ProductRepository productRepository, // задает очередной аргумент или элемент списка
            ProductMapper productMapper // содержит часть объявления или выражения Java-кода
    ) { // открывает область видимости элемента
        this.productRepository = productRepository; // выполняет присваивание или настройку значения
        this.productMapper = productMapper; // выполняет присваивание или настройку значения
    } // закрывает текущий блок кода

    public List<ProductResponse> getAllActiveProducts() { // открывает тело метода, конструктора или управляющего блока
        return productRepository.findAllByActiveTrue() // возвращает результат из метода
                .stream() // продолжает вызов метода или объявление параметров
                .map(productMapper::toResponse) // продолжает вызов метода или объявление параметров
                .toList(); // выполняет инструкцию и завершает ее точкой с запятой
    } // закрывает текущий блок кода

    public ProductResponse getProductById(Long id) { // открывает тело метода, конструктора или управляющего блока
        Product product = getProductOrThrow(id); // создает локальную переменную и присваивает ей значение
        return productMapper.toResponse(product); // возвращает результат из метода
    } // закрывает текущий блок кода

    @Transactional // применяет аннотацию @Transactional к следующему элементу
    public ProductResponse createProduct(ProductCreateRequest request) { // открывает тело метода, конструктора или управляющего блока
        Product product = productMapper.toEntity(request); // создает локальную переменную и присваивает ей значение

        Product savedProduct = productRepository.save(product); // создает локальную переменную и присваивает ей значение

        return productMapper.toResponse(savedProduct); // возвращает результат из метода
    } // закрывает текущий блок кода

    @Transactional // применяет аннотацию @Transactional к следующему элементу
    public ProductResponse updateProduct(Long id, ProductUpdateRequest request) { // открывает тело метода, конструктора или управляющего блока
        Product product = getProductOrThrow(id); // создает локальную переменную и присваивает ей значение

        product.update( // содержит часть объявления или выражения Java-кода
                request.name(), // задает очередной аргумент или элемент списка
                request.description(), // задает очередной аргумент или элемент списка
                request.price(), // задает очередной аргумент или элемент списка
                request.stockQuantity(), // задает очередной аргумент или элемент списка
                request.brand(), // задает очередной аргумент или элемент списка
                request.category() // продолжает вызов метода или объявление параметров
        ); // выполняет инструкцию и завершает ее точкой с запятой

        return productMapper.toResponse(product); // возвращает результат из метода
    } // закрывает текущий блок кода

    @Transactional // применяет аннотацию @Transactional к следующему элементу
    public void deactivateProduct(Long id) { // открывает тело метода, конструктора или управляющего блока
        Product product = getProductOrThrow(id); // создает локальную переменную и присваивает ей значение
        product.deactivate(); // выполняет инструкцию и завершает ее точкой с запятой
    } // закрывает текущий блок кода

    private Product getProductOrThrow(Long id) { // открывает тело метода, конструктора или управляющего блока
        return productRepository.findById(id) // возвращает результат из метода
                .orElseThrow(() -> new ProductNotFoundException(id)); // выполняет инструкцию и завершает ее точкой с запятой
    }} // содержит часть объявления или выражения Java-кода
