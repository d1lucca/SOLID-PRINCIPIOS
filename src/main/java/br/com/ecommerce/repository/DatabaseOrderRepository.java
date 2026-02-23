package br.com.ecommerce.repository;
import java.util.List;

public class DatabaseOrderRepository implements OrderRepository {
    @Override
    public void saveOrder(String customerEmail, List<String> items, double total) {
        System.out.println("Salvando pedido no banco de dados...");
    }
}