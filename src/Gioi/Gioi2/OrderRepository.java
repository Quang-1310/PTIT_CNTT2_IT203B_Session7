package Gioi.Gioi2;

import Kha.Order;

import java.util.List;

public interface OrderRepository {
    public void save(Order order);

    List<Order> findAll();
}
