package br.com.ecommerce;

import br.com.ecommerce.payment.CryptoPayment;
import br.com.ecommerce.payment.PixPayment;
import br.com.ecommerce.repository.DatabaseOrderRepository;
import br.com.ecommerce.service.OrderService;
import br.com.ecommerce.service.SmtpEmailService;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        // 1. Instanciar dependências (Wiring)
        var repository = new DatabaseOrderRepository();
        var emailService = new SmtpEmailService();

        // 2. Injetar no serviço principal
        var service = new OrderService(repository, emailService);

        // 3. Executar
        service.processOrder("gui@email.com", Arrays.asList("Livro", "Mouse"), new CryptoPayment());
    }
}