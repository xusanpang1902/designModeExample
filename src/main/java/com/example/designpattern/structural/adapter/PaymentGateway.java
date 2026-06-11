package com.example.designpattern.structural.adapter;

public interface PaymentGateway {
    PaymentResult pay(PaymentRequest request);
}
