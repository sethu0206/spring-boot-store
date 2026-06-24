package com.codewithmosh.store.controllers;

import com.codewithmosh.store.dto.CheckOutResponseDto;
import com.codewithmosh.store.dto.CheckoutDto;
import com.codewithmosh.store.exceptions.PaymentException;
import com.codewithmosh.store.service.CheckoutService;
import com.stripe.exception.SignatureVerificationException;
import com.stripe.exception.StripeException;
import com.stripe.net.Webhook;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/checkout")
@RequiredArgsConstructor
public class CheckoutController {

    private final CheckoutService checkoutService;

    @Value("${stripe.webhook.secret}")
    private  String webHookSecret;

    @PostMapping("/webhook")
    public ResponseEntity<?> handleWebHook(@RequestHeader(name="Stripe-Signature") String signature,@RequestBody String payload){

        try{
            var webhook= Webhook.constructEvent(payload,signature,webHookSecret);
           var response= checkoutService.handleWebhook(webhook);
           if (response==null){
               ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("webhook couldnot process.Check payment intent");
           }
            return ResponseEntity.ok().build();
        }
        catch(SignatureVerificationException e){
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

    }
    @PostMapping
    public ResponseEntity<?> checkout(@RequestBody CheckoutDto checkoutDto) {
        if(!checkoutService.isCartExists(checkoutDto.getCartId())) {
         return new ResponseEntity<>("Cart does not exist",HttpStatus.BAD_REQUEST);
        }

        var cart=checkoutService.getCart(checkoutDto.getCartId());
        if(cart!=null) {
            if(cart.getCartItems().size() ==0) {
                return new ResponseEntity<>("Cart is empty",HttpStatus.BAD_REQUEST);
            }
        }
        try
        {
            var checkOutResponse= checkoutService.checkout(cart);
//        var checkoutResponse=new CheckOutResponseDto(orderId)
            return ResponseEntity.ok().body(checkOutResponse);
        }
        catch (PaymentException e){
            return new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
        }


    }
}
