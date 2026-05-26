package ra.ss10b1.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ra.ss10b1.entity.CartItem;

import java.util.*;

@Slf4j
@Service
public class CartService {

    private final Map<String, List<CartItem>> carts = new HashMap<>();

    public void addToCart(String userId, String productId, int quantity) {
        log.info("Request thêm sản phẩm vào giỏ: userId={}, productId={}, quantity={}", userId, productId, quantity);

        if (quantity <= 0 || productId.isBlank()) {
            log.warn("Dữ liệu không hợp lệ: userId={}, productId={}, quantity={}", userId, productId, quantity);
            throw new IllegalArgumentException("Số lượng phải > 0 và productId không rỗng");
        }

        List<CartItem> userCart = carts.computeIfAbsent(userId, k -> new ArrayList<>());

        Optional<CartItem> existing = userCart.stream()
                .filter(item -> item.getProductId().equals(productId))
                .findFirst();

        if (existing.isPresent()) {
            existing.get().setQuantity(existing.get().getQuantity() + quantity);
            log.info("Cộng dồn số lượng cho sản phẩm {}. Tổng mới: {}", productId, existing.get().getQuantity());
        } else {
            CartItem newItem = new CartItem((long) (userCart.size() + 1), userId, productId, quantity);
            userCart.add(newItem);
            log.info("Thêm mới sản phẩm {} với số lượng {}", productId, quantity);
        }
    }

    public List<CartItem> getCart(String userId) {
        log.info("Lấy giỏ hàng cho userId={}", userId);
        return carts.getOrDefault(userId, Collections.emptyList());
    }
}
