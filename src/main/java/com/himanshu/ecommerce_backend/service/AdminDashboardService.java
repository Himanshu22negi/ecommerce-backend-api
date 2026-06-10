package com.himanshu.ecommerce_backend.service;

import com.himanshu.ecommerce_backend.dto.DashboardMetricsDTO;
import com.himanshu.ecommerce_backend.repository.OrderRepository;
import com.himanshu.ecommerce_backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class AdminDashboardService {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;

    public DashboardMetricsDTO getMetrics() {
        DashboardMetricsDTO metrics = new DashboardMetricsDTO();
        
        // Use Spring's built-in count() method
        metrics.setTotalUsers(userRepository.count());
        metrics.setTotalOrders(orderRepository.count());

        // Use our custom query
        BigDecimal sales = orderRepository.sumTotalSales();
        
        // Safety check: if there are 0 orders, the sum might be null. Let's return 0 instead of crashing!
        metrics.setTotalSales(sales != null ? sales : BigDecimal.ZERO);

        return metrics;
    }
}