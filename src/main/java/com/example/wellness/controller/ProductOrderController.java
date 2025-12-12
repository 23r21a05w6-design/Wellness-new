package com.example.wellness.controller;

import com.example.wellness.model.ProductOrder;
import com.example.wellness.repo.ProductOrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/order")
@RequiredArgsConstructor
public class ProductOrderController {

    private final ProductOrderRepository repo;

    @PostMapping
    public ProductOrder placeOrder(@RequestBody ProductOrder order) {
        order.setStatus("PLACED");
        return repo.save(order);
    }

    @GetMapping("/user/{userId}")
    public Object userOrders(@PathVariable Long userId) {
        return repo.findByUserId(userId);
    }
}
