package ra.ss10b1.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CartItemRequest {
    @NotBlank
    private String userId;

    @NotBlank
    private String productId;

    @NotNull
    @Min(1)
    private Integer quantity;
}
