package com.re.ex.service;

import com.re.ex.dto.RevenueResponse;
import com.re.ex.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.YearMonth;

@Service
@RequiredArgsConstructor
public class ReportService {

    private final OrderRepository orderRepository;

    public RevenueResponse getRevenue(String type, String periodValue) {
        LocalDateTime start;
        LocalDateTime end;
        String label;

        switch (type.toLowerCase()) {
            case "day" -> {
                LocalDate date = (periodValue != null) ? LocalDate.parse(periodValue) : LocalDate.now();
                start = date.atStartOfDay();
                end = date.atTime(LocalTime.MAX);
                label = "Day: " + date;
            }
            case "month" -> {
                YearMonth yearMonth = (periodValue != null) ? YearMonth.parse(periodValue) : YearMonth.now();
                start = yearMonth.atDay(1).atStartOfDay();
                end = yearMonth.atEndOfMonth().atTime(LocalTime.MAX);
                label = "Month: " + yearMonth;
            }
            case "year" -> {
                int year = (periodValue != null) ? Integer.parseInt(periodValue) : LocalDate.now().getYear();
                start = LocalDate.of(year, 1, 1).atStartOfDay();
                end = LocalDate.of(year, 12, 31).atTime(LocalTime.MAX);
                label = "Year: " + year;
            }
            default -> throw new RuntimeException("Invalid type: " + type + ". Use day, month, or year");
        }

        BigDecimal totalRevenue = orderRepository.sumTotalMoneyBetween(start, end);
        Long totalOrders = orderRepository.countByCreatedDateBetween(start, end);

        return RevenueResponse.builder()
                .period(label)
                .totalRevenue(totalRevenue)
                .totalOrders(totalOrders)
                .build();
    }
}
