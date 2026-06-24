package com.codewithmosh.store.service;

import com.codewithmosh.store.dto.CheckOutResponseDto;
import com.codewithmosh.store.entities.Order;
import com.codewithmosh.store.exceptions.PaymentException;
import com.codewithmosh.store.repositories.CartRepository;
import com.codewithmosh.store.repositories.OrderRepository;
import com.stripe.exception.StripeException;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import com.stripe.model.checkout.Session;
import com.stripe.param.checkout.SessionCreateParams;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
@Getter
@Setter
public class StripeGateway implements PaymentGateway {
    //private final CheckoutSession checkoutSession;
    private final OrderRepository orderRepository;
    private final CartRepository cartRepository;

    @Value("${websiteUrl}")
    private  String websiteUrl;

    @Override
    public CheckoutSession createCheckoutSession(Order order) throws PaymentException {

        try
        {
            orderRepository.save(order);
            //create checkout session
            var builder=SessionCreateParams.builder().setMode(SessionCreateParams.Mode.PAYMENT)
                    .setSuccessUrl(websiteUrl)
                    .setCancelUrl(websiteUrl)
                    .putMetadata("orderId",order.getId().toString());
            order.getOrderItems().forEach(item->{
                var lineItem= SessionCreateParams.LineItem.builder()
                        .setQuantity(Long.valueOf(item.getQuantity()))
                        .setPriceData(
                                SessionCreateParams.LineItem.PriceData.builder()
                                        .setCurrency("USD")
                                        .setUnitAmountDecimal(item.getProduct().getPrice().multiply(BigDecimal.valueOf(100)))
                                        .setProductData(
                                                SessionCreateParams.LineItem.PriceData.ProductData
                                                        .builder().setName(item.getProduct().getName()).build()
                                        )
                                        .build()
                        ).build();
                builder.addLineItem(lineItem);
            });
            var session=Session.create(builder.build());
            var checkoutSession=new CheckoutSession(session.getUrl());
            return checkoutSession;

        } catch (StripeException e) {
            System.out.println("Strip exception"+e.getMessage());
            orderRepository.deleteById(order.getId());
            throw new PaymentException("Payment gateway exception "+e.getMessage());
        }

    }
}
