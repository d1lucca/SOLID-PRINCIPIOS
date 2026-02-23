package br.com.ecommerce.payment;

class CreditCardPayment implements PaymentStrategy {
        public void processPayment(double amount) {
            System.out.println("Pagando com cartão de crédito: " + amount);
    }
}
