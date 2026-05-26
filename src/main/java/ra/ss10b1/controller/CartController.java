package ra.ss10b1.controller;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.ss10b1.dto.CartItemRequest;
import ra.ss10b1.entity.CartItem;
import ra.ss10b1.service.CartService;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/cart")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @PostMapping("/add")
    public ResponseEntity<String> addToCart(@Valid @RequestBody CartItemRequest request) {
        try {
            cartService.addToCart(request.getUserId(), request.getProductId(), request.getQuantity());
            return ResponseEntity.ok("Thêm sản phẩm thành công");
        } catch (IllegalArgumentException e) {
            log.warn("Request không hợp lệ: {}", e.getMessage());
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            log.error("Lỗi hệ thống khi thêm sản phẩm", e);
            return ResponseEntity.internalServerError().body("Có lỗi xảy ra");
        }
    }

    @GetMapping("/{userId}")
    public ResponseEntity<List<CartItem>> getCart(@PathVariable String userId) {
        List<CartItem> cart = cartService.getCart(userId);
        return ResponseEntity.ok(cart);
    }
}
