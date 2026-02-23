package br.com.ecommerce.service;

import br.com.ecommerce.payment.PaymentStrategy;
import br.com.ecommerce.repository.OrderRepository;
import java.util.List;

public class OrderService {
    private final OrderRepository repository;
    private final EmailService emailService;

    // Injeção de dependência via construtor
    public OrderService(OrderRepository repository, EmailService emailService) {
        this.repository = repository;
        this.emailService = emailService;
    }

    public void processOrder(String customerEmail, List<String> items, PaymentStrategy paymentMethod) {
        double total = 0;
        for (String item : items) {
            total += 10.0; // Lógica simplificada
        }

        paymentMethod.processPayment(total);
        repository.saveOrder(customerEmail, items, total);
        emailService.sendConfirmation(customerEmail);
    }
}