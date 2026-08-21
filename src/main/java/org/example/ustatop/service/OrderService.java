package org.example.ustatop.service;

import lombok.RequiredArgsConstructor;
import org.example.ustatop.dto.OrderRequestDto;
import org.example.ustatop.entity.Category;
import org.example.ustatop.entity.Order;
import org.example.ustatop.entity.User;
import org.example.ustatop.repository.CategoryRepository;
import org.example.ustatop.repository.OrderRepository;
import org.example.ustatop.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;

    public String createOrder(String customerUsername, OrderRequestDto dto) {
        User customer = userRepository.findByUsername(customerUsername)
                .orElseThrow(() -> new RuntimeException("Buyurtmachi (Customer) topilmadi!"));

        Category category = categoryRepository.findById(dto.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Kategoriya topilmadi!"));

        Order order = new Order();
        order.setTitle(dto.getTitle());
        order.setDescription(dto.getDescription());
        order.setAddress(dto.getAddress());
        order.setBudget(dto.getBudget());
        order.setCustomer(customer);
        order.setCategory(category);

        orderRepository.save(order);
        return "Buyurtma muvaffaqiyatli yaratildi!";
    }

    public List<Order> getCustomerOrders(String username) {
        User customer = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Foydalanuvchi topilmadi!"));
        return orderRepository.findByCustomerId(customer.getId());
    }
}