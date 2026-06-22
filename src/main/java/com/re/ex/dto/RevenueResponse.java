package com.re.ex.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
@AllArgsConstructor
public class RevenueResponse {

    private String period;
    private BigDecimal totalRevenue;
    private Long totalOrders;
}
