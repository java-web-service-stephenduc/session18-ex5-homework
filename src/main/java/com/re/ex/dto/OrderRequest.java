package com.re.ex.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.util.List;

@Data
public class OrderRequest {

    @NotEmpty(message = "Order must have at least one item")
    private List<ItemRequest> items;

    @Data
    public static class ItemRequest {
        @Positive
        private Long productId;

        @Positive
        private Integer quantity;
    }
}
