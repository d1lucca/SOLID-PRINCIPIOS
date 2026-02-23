package br.com.ecommerce.payment;

public class PixPayment implements PaymentStrategy {
    @Override
    public void processPayment(double amount) {
        System.out.println("Pagando com PIX: " + amount);
    }
}