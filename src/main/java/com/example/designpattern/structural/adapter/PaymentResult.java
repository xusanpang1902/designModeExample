package com.example.designpattern.structural.adapter;

public record PaymentResult(boolean success, String transactionNo, String message) {
}
