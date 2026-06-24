package com.myspringbootapp.store.service;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Getter
@Setter

public class CheckoutSession {
    private String sessionUrl;
}
