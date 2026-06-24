package com.myspringbootapp.store.service;

import com.myspringbootapp.store.dto.OrderDto;
import com.myspringbootapp.store.entities.User;
import com.myspringbootapp.store.mapper.OrderMapper;
import com.myspringbootapp.store.repositories.OrderRepository;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
@Getter
@Setter
public class OrderService {
    private final OrderRepository orderRepository;
    private final OrderMapper orderMapper;

    public List<OrderDto> getAllOrders(User user) {

        var orders=orderRepository.findAllByCustomer(user);
        List<OrderDto> orderDtos=new ArrayList<>();
        orders.forEach(order->{orderDtos.add(orderMapper.toOrderDto(order));});
        return orderDtos;
    }

    public OrderDto getOrder(Long orderId) {

        var order=orderRepository.findById(orderId);

        var orderDto=orderMapper.toOrderDto(order.stream().findFirst().get());
        return orderDto;
    }

}
