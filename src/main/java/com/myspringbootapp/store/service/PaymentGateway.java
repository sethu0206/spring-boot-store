package com.myspringbootapp.store.service;

import com.myspringbootapp.store.entities.Order;

public interface PaymentGateway {
     CheckoutSession  createCheckoutSession(Order order);
}
