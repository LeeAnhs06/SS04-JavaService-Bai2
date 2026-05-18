package org.example.ss04javaservicebai2;

import org.example.ss04javaservicebai2.Order;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1")
public class OrderController {

    @PostMapping("/orders")
    public Order createOrder(@RequestBody Order incomingOrder) {
        incomingOrder.setOrderId(UUID.randomUUID().toString());

        return incomingOrder;
    }
}