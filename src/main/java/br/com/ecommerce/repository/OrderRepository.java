package br.com.ecommerce.repository;
import java.util.List;

public interface OrderRepository {
    void saveOrder(String customerEmail, List<String> items, double total);
}