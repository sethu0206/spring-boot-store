package com.codewithmosh.store.service;

import com.codewithmosh.store.dto.CheckOutResponseDto;
import com.codewithmosh.store.dto.PaymentResultDto;
import com.codewithmosh.store.entities.Cart;
import com.codewithmosh.store.entities.Order;
import com.codewithmosh.store.entities.OrderItem;
import com.codewithmosh.store.exceptions.PaymentException;
import com.codewithmosh.store.repositories.CartRepository;
import com.codewithmosh.store.repositories.OrderRepository;
import com.codewithmosh.store.repositories.UserRepository;
import com.stripe.exception.StripeException;
import com.stripe.model.Event;
import com.stripe.model.PaymentIntent;
import com.stripe.model.PaymentMethod;
import com.stripe.model.checkout.Session;
import com.stripe.param.checkout.SessionCreateParams;
import lombok.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.parameters.P;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@Getter
@Setter
@RequiredArgsConstructor

public class CheckoutService {

    private final CartRepository cartRepository;
    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final PaymentGateway paymentGateway;

    @Value("${stripe.webhook.secret}")
    private  String webHookSecret;

    public boolean isCartExists(Integer cartId) {
        var cart=getCart(cartId);
        if(cart==null) {
            return false;
        }
        return true;
    }

    public  Cart getCart(Integer cartId) {

        return cartRepository.findById(cartId).orElse(null);
    }

    @Transactional
    public CheckOutResponseDto checkout(Cart cart) throws PaymentException {

        Order order=new Order();
        var authentication= SecurityContextHolder.getContext().getAuthentication();
        var email=authentication.getPrincipal().toString();
        var user=userRepository.findByEmail(email);
        order.setStatus("PENDING");
        order.setCreatedAt(LocalDateTime.now());
        List<OrderItem> orderItems=new ArrayList<>();
        cart.getCartItems().forEach(item->{
            OrderItem orderItem=new OrderItem();
            orderItem.setOrder(order);
            orderItem.setQuantity(item.getQuantity());
            orderItem.setTotalPrice(item.getTotal());
            orderItem.setProduct(item.getProduct());
           // orderItem.setOrder();
            orderItems.add(orderItem);
        });
        order.setCustomer(user);
        order.setOrderItems(orderItems);
        order.totalPrice();
//        try
//        {
//            orderRepository.save(order);
//            //create checkout session
//            var builder=SessionCreateParams.builder().setMode(SessionCreateParams.Mode.PAYMENT)
//                    .setSuccessUrl(websiteUrl)
//                    .setCancelUrl(websiteUrl);
//            order.getOrderItems().forEach(item->{
//                var lineItem= SessionCreateParams.LineItem.builder()
//                        .setQuantity(Long.valueOf(item.getQuantity()))
//                        .setPriceData(
//                                SessionCreateParams.LineItem.PriceData.builder()
//                                        .setCurrency("USD")
//                                        .setUnitAmountDecimal(item.getProduct().getPrice())
//                                        .setProductData(
//                                                SessionCreateParams.LineItem.PriceData.ProductData
//                                                        .builder().setName(item.getProduct().getName()).build()
//                                        )
//                                        .build()
//                        ).build();
//                builder.addLineItem(lineItem);
//            });
//            var session=Session.create(builder.build());
//            cartRepository.deleteById(cart.getId());
//            var checkoutResponse=new CheckOutResponseDto(order.getId(),session.getUrl());
//            return checkoutResponse;
//
//        } catch (StripeException e) {
//            System.out.println("Strip exception"+e.getMessage());
//            orderRepository.deleteById(order.getId());
//            throw e;
//        }
        try{
            var checkoutSession=paymentGateway.createCheckoutSession(order);
            cartRepository.deleteById(cart.getId());
            var checkoutResponse=new CheckOutResponseDto(order.getId(),checkoutSession.getSessionUrl());
            return checkoutResponse;
        } catch (PaymentException e) {
            throw e;
        }

           }


    public PaymentResultDto updateOrderStatus(PaymentIntent paymentIntent,String status)   {
        if(paymentIntent!=null)
        {
            var orderId=paymentIntent.getMetadata().get("orderId");
            var order=orderRepository.findById(Long.valueOf(orderId)).orElse(null);
            if(order!=null)
            {
                order.setStatus(status);
                orderRepository.save(order);
                return new PaymentResultDto(status,Long.valueOf(orderId));
            }

        }
        System.out.println("paymentIntent null");
        return null;

    }

    public PaymentResultDto handleWebhook(Event event)
    {
        var stripeObject=event.getDataObjectDeserializer().getObject().orElseThrow(()->{
            throw new PaymentException("Payment stripe object is invalid.Check stripe sdk version");
        });

                switch (event.getType())
                {
                    case "payment_intent.succeeded" -> {
                        var paymentIntent=(PaymentIntent) stripeObject;
                        return updateOrderStatus(paymentIntent,"PAID");
                        //return new PaymentResultDto();
                    }
                    case "payment_intent.failed" -> {
                        var paymentIntent=(PaymentIntent) stripeObject;
                       return updateOrderStatus(paymentIntent,"FAILED");
                    }
                }
            return null;

        }
}
