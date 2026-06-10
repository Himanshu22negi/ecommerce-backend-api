package com.himanshu.ecommerce_backend.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class DashboardMetricsDTO {
    private BigDecimal totalSales;
    private Long totalOrders;
    private Long totalUsers;
}