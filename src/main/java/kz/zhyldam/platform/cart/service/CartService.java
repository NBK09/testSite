package kz.zhyldam.platform.cart.service;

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

@Service
@Transactional(readOnly = true)
public class CartService {

    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final ProductRepository productRepository;
    private final CurrentUserService currentUserService;
    private final CartMapper cartMapper;

    public CartService(
            CartRepository cartRepository,
            CartItemRepository cartItemRepository,
            ProductRepository productRepository,
            CurrentUserService currentUserService,
            CartMapper cartMapper
    ) {
        this.cartRepository = cartRepository;
        this.cartItemRepository = cartItemRepository;
        this.productRepository = productRepository;
        this.currentUserService = currentUserService;
        this.cartMapper = cartMapper;
    }

    @Transactional
    public CartResponse getCart(Jwt jwt) {
        AppUser user = currentUserService.getCurrentUser(jwt);
        Cart cart = getOrCreateCart(user);

        return cartMapper.toResponse(cart);
    }

    @Transactional
    public CartResponse addItem(Jwt jwt, AddCartItemRequest request) {
        AppUser user = currentUserService.getCurrentUser(jwt);
        Cart cart = getOrCreateCart(user);
        Product product = getAvailableProduct(request.productId());

        Integer requestedQuantity = request.quantity();

        CartItem cartItem = cartItemRepository.findByCartAndProduct(cart, product)
                .orElse(null);

        if (cartItem == null) {
            validateStock(product, requestedQuantity);

            CartItem newItem = new CartItem(product, requestedQuantity);
            cart.addItem(newItem);
        } else {
            Integer newQuantity = cartItem.getQuantity() + requestedQuantity;
            validateStock(product, newQuantity);

            cartItem.changeQuantity(newQuantity);
        }

        return cartMapper.toResponse(cart);
    }

    @Transactional
    public CartResponse updateItemQuantity(Jwt jwt, Long productId, UpdateCartItemRequest request) {
        AppUser user = currentUserService.getCurrentUser(jwt);
        Cart cart = getOrCreateCart(user);
        Product product = getAvailableProduct(productId);

        CartItem cartItem = cartItemRepository.findByCartAndProduct(cart, product)
                .orElseThrow(() -> new CartItemNotFoundException(productId));

        validateStock(product, request.quantity());

        cartItem.changeQuantity(request.quantity());

        return cartMapper.toResponse(cart);
    }

    @Transactional
    public void removeItem(Jwt jwt, Long productId) {
        AppUser user = currentUserService.getCurrentUser(jwt);
        Cart cart = getOrCreateCart(user);
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ProductNotFoundException(productId));

        CartItem cartItem = cartItemRepository.findByCartAndProduct(cart, product)
                .orElseThrow(() -> new CartItemNotFoundException(productId));

        cart.removeItem(cartItem);
    }

    private Cart getOrCreateCart(AppUser user) {
        return cartRepository.findByAppUser(user)
                .orElseGet(() -> cartRepository.save(new Cart(user)));
    }

    private Product getAvailableProduct(Long productId) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ProductNotFoundException(productId));

        if (!Boolean.TRUE.equals(product.getActive())) {
            throw new ProductNotAvailableException(productId);
        }

        return product;
    }

    private void validateStock(Product product, Integer requestedQuantity) {
        if (requestedQuantity > product.getStockQuantity()) {
            throw new InsufficientStockException(
                    product.getId(),
                    requestedQuantity,
                    product.getStockQuantity()
            );
        }
    }
}