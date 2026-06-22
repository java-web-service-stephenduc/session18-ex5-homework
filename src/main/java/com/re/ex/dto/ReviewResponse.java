package com.re.ex.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
public class ReviewResponse {

    private Long id;
    private Long productId;
    private String productName;
    private String customerEmail;
    private Integer rating;
    private String comment;
    private LocalDateTime createdDate;
}
