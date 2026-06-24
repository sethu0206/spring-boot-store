package com.codewithmosh.store.controllers;

import com.codewithmosh.store.dto.OrderDto;
import com.codewithmosh.store.repositories.CartItemRepository;
import com.codewithmosh.store.repositories.OrderRepository;
import com.codewithmosh.store.repositories.UserRepository;
import com.codewithmosh.store.service.OrderService;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.jaxb.SpringDataJaxb;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/orders")
@AllArgsConstructor
public class OrderController {

    private final OrderService orderService;
    private final UserRepository userRepository;
    private final OrderRepository orderRepository;
//    @GetMapping("{orderId}")
//    public ResponseEntity<OrderDto> getOrder(@PathVariable("orderId") Long orderId){
//
//    }

    @GetMapping
    public ResponseEntity<List<OrderDto>> getAllOrders() {
        var authentication = SecurityContextHolder.getContext().getAuthentication();
        var email = authentication.getPrincipal().toString();
        var user=userRepository.findByEmail(email);
        var orderDtos=orderService.getAllOrders(user);
        return ResponseEntity.ok().body(orderDtos);

    }

    @GetMapping("{orderId}")
    public ResponseEntity<OrderDto> getOrder(@PathVariable Long orderId) {
            var order=orderRepository.findById(orderId).orElse(null);
            if(order==null) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
            }
            var auth=SecurityContextHolder.getContext().getAuthentication();
            var email=auth.getPrincipal().toString();
            if(!order.getCustomer().getEmail().equals(email))
            {
                return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
            }
           return ResponseEntity.ok().body(orderService.getOrder(orderId));

    }
}
