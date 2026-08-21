package org.example.ustatop.controller;
import lombok.RequiredArgsConstructor;
import org.example.ustatop.dto.OrderRequestDto;
import org.example.ustatop.entity.Order;
import org.example.ustatop.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/v1/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<String> createOrder(Principal principal, @RequestBody OrderRequestDto dto) {
        String response = orderService.createOrder(principal.getName(), dto);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/my")
    public ResponseEntity<List<Order>> getMyOrders(Principal principal) {
        List<Order> orders = orderService.getCustomerOrders(principal.getName());
        return ResponseEntity.ok(orders);
    }
}