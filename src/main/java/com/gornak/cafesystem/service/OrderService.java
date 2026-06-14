package com.gornak.cafesystem.service;

import com.gornak.cafesystem.dto.request.OrderRequest;
import com.gornak.cafesystem.dto.response.OrderResponse;
import com.gornak.cafesystem.dto.response.PageResponse;
import com.gornak.cafesystem.entity.MenuItem;
import com.gornak.cafesystem.entity.Order;
import com.gornak.cafesystem.entity.OrderItem;
import com.gornak.cafesystem.entity.User;
import com.gornak.cafesystem.enums.OrderStatus;
import com.gornak.cafesystem.exception.ResourceNotFoundException;
import com.gornak.cafesystem.mapper.OrderMapper;
import com.gornak.cafesystem.repository.MenuItemRepository;
import com.gornak.cafesystem.repository.OrderRepository;
import com.gornak.cafesystem.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final MenuItemRepository menuItemRepository;
    private final UserRepository userRepository;
    private final OrderMapper orderMapper;

    public PageResponse<OrderResponse> getAll(OrderStatus status, Pageable pageable) {
        var page = status != null
                ? orderRepository.findByStatus(status, pageable)
                : orderRepository.findAll(pageable);
        return PageResponse.of(page, orderMapper::toResponse);
    }

    public OrderResponse getById(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id: " + id));
        return orderMapper.toResponse(order);
    }

    public List<OrderResponse> getByStatus(OrderStatus status) {
        return orderMapper.toResponseList(orderRepository.findByStatus(status));
    }

    public List<OrderResponse> getByTableNumber(Integer tableNumber) {
        return orderMapper.toResponseList(orderRepository.findByTableNumber(tableNumber));
    }

    public List<OrderResponse> getByUser(String email) {
        return orderMapper.toResponseList(orderRepository.findByCreatedByEmail(email));
    }

    @Transactional
    public OrderResponse create(OrderRequest request, String userEmail) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + userEmail));

        Order order = Order.builder()
                .tableNumber(request.getTableNumber())
                .status(OrderStatus.PENDING)
                .createdBy(user)
                .build();

        List<OrderItem> items = request.getItems().stream().map(itemRequest -> {
            MenuItem menuItem = menuItemRepository.findById(itemRequest.getMenuItemId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Menu item not found with id: " + itemRequest.getMenuItemId()));
            if (!menuItem.isAvailable()) {
                throw new IllegalArgumentException("Menu item is not available: " + menuItem.getName());
            }
            return OrderItem.builder()
                    .order(order)
                    .menuItem(menuItem)
                    .quantity(itemRequest.getQuantity())
                    .price(menuItem.getPrice())
                    .build();
        }).toList();

        order.setOrderItems(items);
        return orderMapper.toResponse(orderRepository.save(order));
    }

    @Transactional
    public OrderResponse updateStatus(Long id, OrderStatus status) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id: " + id));
        order.setStatus(status);
        return orderMapper.toResponse(orderRepository.save(order));
    }

    public void delete(Long id) {
        if (!orderRepository.existsById(id)) {
            throw new ResourceNotFoundException("Order not found with id: " + id);
        }
        orderRepository.deleteById(id);
    }
}
