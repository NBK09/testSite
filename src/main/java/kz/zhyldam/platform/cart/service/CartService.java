package kz.zhyldam.platform.cart.service; // объявляет пакет, в котором находится этот Java-файл

import kz.zhyldam.platform.cart.DTO.AddCartItemRequest;
import kz.zhyldam.platform.cart.DTO.CartResponse;
import kz.zhyldam.platform.cart.DTO.UpdateCartItemRequest;
import kz.zhyldam.platform.cart.mappers.CartMapper;
import kz.zhyldam.platform.cart.model.Cart;
import kz.zhyldam.platform.cart.model.CartItem;
import kz.zhyldam.platform.cart.repository.CartItemRepository;
import kz.zhyldam.platform.cart.repository.CartRepository;
import kz.zhyldam.platform.common.exception.CartItemNotFoundException;
import kz.zhyldam.platform.common.exception.InsufficientStockException;
import kz.zhyldam.platform.common.exception.ProductNotAvailableException;
import kz.zhyldam.platform.common.exception.ProductNotFoundException;
import kz.zhyldam.platform.product.Product;
import kz.zhyldam.platform.product.ProductRepository;
import kz.zhyldam.platform.users.CurrentUserService;
import kz.zhyldam.platform.users.model.AppUser;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service // применяет аннотацию @Service к следующему элементу
@Transactional(readOnly = true) // применяет аннотацию @Transactional к следующему элементу
/**
 * CartService — класс, отвечающий за соответствующую часть бизнес-логики приложения.
 */
public class CartService { // объявляет класс и открывает его область ответственности

    private final CartRepository cartRepository; // объявляет неизменяемую зависимость или поле класса
    private final CartItemRepository cartItemRepository; // объявляет неизменяемую зависимость или поле класса
    private final ProductRepository productRepository; // объявляет неизменяемую зависимость или поле класса
    private final CurrentUserService currentUserService; // объявляет неизменяемую зависимость или поле класса
    private final CartMapper cartMapper; // объявляет неизменяемую зависимость или поле класса

    public CartService( // объявляет поле, метод или вложенный элемент класса
            CartRepository cartRepository, // задает очередной аргумент или элемент списка
            CartItemRepository cartItemRepository, // задает очередной аргумент или элемент списка
            ProductRepository productRepository, // задает очередной аргумент или элемент списка
            CurrentUserService currentUserService, // задает очередной аргумент или элемент списка
            CartMapper cartMapper // содержит часть объявления или выражения Java-кода
    ) { // открывает область видимости элемента
        this.cartRepository = cartRepository; // выполняет присваивание или настройку значения
        this.cartItemRepository = cartItemRepository; // выполняет присваивание или настройку значения
        this.productRepository = productRepository; // выполняет присваивание или настройку значения
        this.currentUserService = currentUserService; // выполняет присваивание или настройку значения
        this.cartMapper = cartMapper; // выполняет присваивание или настройку значения
    } // закрывает текущий блок кода

    @Transactional // применяет аннотацию @Transactional к следующему элементу
    public CartResponse getCart(Jwt jwt) { // открывает тело метода, конструктора или управляющего блока
        AppUser user = currentUserService.getCurrentUser(jwt); // создает локальную переменную и присваивает ей значение
        Cart cart = getOrCreateCart(user); // создает локальную переменную и присваивает ей значение

        return cartMapper.toResponse(cart); // возвращает результат из метода
    } // закрывает текущий блок кода

    @Transactional // применяет аннотацию @Transactional к следующему элементу
    public CartResponse addItem(Jwt jwt, AddCartItemRequest request) { // открывает тело метода, конструктора или управляющего блока
        AppUser user = currentUserService.getCurrentUser(jwt); // создает локальную переменную и присваивает ей значение
        Cart cart = getOrCreateCart(user); // создает локальную переменную и присваивает ей значение
        Product product = getAvailableProduct(request.productId()); // создает локальную переменную и присваивает ей значение

        Integer requestedQuantity = request.quantity(); // создает локальную переменную и присваивает ей значение

        CartItem cartItem = cartItemRepository.findByCartAndProduct(cart, product) // создает локальную переменную и присваивает ей значение
                .orElse(null); // выполняет инструкцию и завершает ее точкой с запятой

        if (cartItem == null) { // открывает тело метода, конструктора или управляющего блока
            validateStock(product, requestedQuantity); // выполняет инструкцию и завершает ее точкой с запятой

            CartItem newItem = new CartItem(product, requestedQuantity); // создает локальную переменную и присваивает ей значение
            cart.addItem(newItem); // выполняет инструкцию и завершает ее точкой с запятой
        } else { // открывает область видимости элемента
            Integer newQuantity = cartItem.getQuantity() + requestedQuantity; // создает локальную переменную и присваивает ей значение
            validateStock(product, newQuantity); // выполняет инструкцию и завершает ее точкой с запятой

            cartItem.changeQuantity(newQuantity); // выполняет инструкцию и завершает ее точкой с запятой
        } // закрывает текущий блок кода

        return cartMapper.toResponse(cart); // возвращает результат из метода
    } // закрывает текущий блок кода

    @Transactional // применяет аннотацию @Transactional к следующему элементу
    public CartResponse updateItemQuantity(Jwt jwt, Long productId, UpdateCartItemRequest request) { // открывает тело метода, конструктора или управляющего блока
        AppUser user = currentUserService.getCurrentUser(jwt); // создает локальную переменную и присваивает ей значение
        Cart cart = getOrCreateCart(user); // создает локальную переменную и присваивает ей значение
        Product product = getAvailableProduct(productId); // создает локальную переменную и присваивает ей значение

        CartItem cartItem = cartItemRepository.findByCartAndProduct(cart, product) // создает локальную переменную и присваивает ей значение
                .orElseThrow(() -> new CartItemNotFoundException(productId)); // выполняет инструкцию и завершает ее точкой с запятой

        validateStock(product, request.quantity()); // выполняет инструкцию и завершает ее точкой с запятой

        cartItem.changeQuantity(request.quantity()); // выполняет инструкцию и завершает ее точкой с запятой

        return cartMapper.toResponse(cart); // возвращает результат из метода
    } // закрывает текущий блок кода

    @Transactional // применяет аннотацию @Transactional к следующему элементу
    public void removeItem(Jwt jwt, Long productId) { // открывает тело метода, конструктора или управляющего блока
        AppUser user = currentUserService.getCurrentUser(jwt); // создает локальную переменную и присваивает ей значение
        Cart cart = getOrCreateCart(user); // создает локальную переменную и присваивает ей значение
        Product product = productRepository.findById(productId) // создает локальную переменную и присваивает ей значение
                .orElseThrow(() -> new ProductNotFoundException(productId)); // выполняет инструкцию и завершает ее точкой с запятой

        CartItem cartItem = cartItemRepository.findByCartAndProduct(cart, product) // создает локальную переменную и присваивает ей значение
                .orElseThrow(() -> new CartItemNotFoundException(productId)); // выполняет инструкцию и завершает ее точкой с запятой

        cart.removeItem(cartItem); // выполняет инструкцию и завершает ее точкой с запятой
    } // закрывает текущий блок кода

    private Cart getOrCreateCart(AppUser user) { // открывает тело метода, конструктора или управляющего блока
        return cartRepository.findByAppUser(user) // возвращает результат из метода
                .orElseGet(() -> cartRepository.save(new Cart(user))); // выполняет инструкцию и завершает ее точкой с запятой
    } // закрывает текущий блок кода

    private Product getAvailableProduct(Long productId) { // открывает тело метода, конструктора или управляющего блока
        Product product = productRepository.findById(productId) // создает локальную переменную и присваивает ей значение
                .orElseThrow(() -> new ProductNotFoundException(productId)); // выполняет инструкцию и завершает ее точкой с запятой

        if (!Boolean.TRUE.equals(product.getActive())) { // открывает тело метода, конструктора или управляющего блока
            throw new ProductNotAvailableException(productId); // выбрасывает исключение с описанием ошибки
        } // закрывает текущий блок кода

        return product; // возвращает результат из метода
    } // закрывает текущий блок кода

    private void validateStock(Product product, Integer requestedQuantity) { // открывает тело метода, конструктора или управляющего блока
        if (requestedQuantity > product.getStockQuantity()) { // открывает тело метода, конструктора или управляющего блока
            throw new InsufficientStockException( // выбрасывает исключение с описанием ошибки
                    product.getId(), // задает очередной аргумент или элемент списка
                    requestedQuantity, // задает очередной аргумент или элемент списка
                    product.getStockQuantity() // продолжает вызов метода или объявление параметров
            ); // выполняет инструкцию и завершает ее точкой с запятой
        } // закрывает текущий блок кода
    } // закрывает текущий блок кода
} // закрывает текущий блок кода
