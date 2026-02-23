package br.com.ecommerce.payment;

public interface PaymentStrategy {
    void processPayment(double amount);
}