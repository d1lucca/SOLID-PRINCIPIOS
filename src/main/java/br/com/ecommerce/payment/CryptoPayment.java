package br.com.ecommerce.payment;

// Novo metodo de pagamento adicionado
public class CryptoPayment implements PaymentStrategy {
    @Override
    public void processPayment(double amount) {
        System.out.println("Pagando com Criptomoeda (Bitcoin/ETH): " + amount);
    }
}
