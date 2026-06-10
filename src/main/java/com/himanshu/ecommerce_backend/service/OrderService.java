package com.himanshu.ecommerce_backend.service;

import com.himanshu.ecommerce_backend.entity.*;
import com.himanshu.ecommerce_backend.repository.CartRepository;
import com.himanshu.ecommerce_backend.repository.OrderRepository;
import com.himanshu.ecommerce_backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final CartRepository cartRepository;
    private final UserRepository userRepository;

    // @Transactional ensures that if any part of this process crashes, 
    // the whole thing rolls back so we don't accidentally empty the cart without saving the order!
    @Transactional 
    public Order placeOrder(String userEmail) {
        // 1. Find the User
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // 2. Find the User's Cart
        Cart cart = cartRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Cart not found"));

        if (cart.getItems().isEmpty()) {
            throw new RuntimeException("Your cart is empty. Cannot place an order.");
        }

        // 3. Create a brand new Order (The Receipt)
        Order order = new Order();
        order.setUser(user);
        order.setOrderDate(LocalDateTime.now());
        order.setStatus("PENDING");

        // 4. Move items from Cart to Order and calculate the total
        BigDecimal total = BigDecimal.ZERO;
        
        for (CartItem cartItem : cart.getItems()) {
            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setProduct(cartItem.getProduct());
            orderItem.setQuantity(cartItem.getQuantity());
            orderItem.setPrice(cartItem.getProduct().getPrice()); // Lock in today's price!

            order.getItems().add(orderItem);
            
            // Calculate total for this item (price * quantity) and add to running total
            BigDecimal itemTotal = cartItem.getProduct().getPrice()
                    .multiply(BigDecimal.valueOf(cartItem.getQuantity()));
            total = total.add(itemTotal);
        }
        
        order.setTotalAmount(total);

        // 5. Save the Order to the database
        Order savedOrder = orderRepository.save(order);

        // 6. Empty the Cart so the user can start shopping again!
        cart.getItems().clear();
        cartRepository.save(cart);

        return savedOrder;
    }
    // 1. Fetch every order in the database
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    // 2. Update the status of a specific order
    public Order updateOrderStatus(Long orderId, String newStatus) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found with id: " + orderId));
        
        order.setStatus(newStatus);
        return orderRepository.save(order);
    }
}