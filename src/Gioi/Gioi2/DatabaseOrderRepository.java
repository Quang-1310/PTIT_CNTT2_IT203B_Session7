package Gioi.Gioi2;

import Kha.Order;

import java.util.List;

class DatabaseOrderRepository implements OrderRepository {
    @Override
    public void save(Order order) {
        System.out.println("Lưu đơn hàng vào database: " + order.getOrderId());
    }

    @Override
    public List<Order> findAll() {
        System.out.println("Đang truy vấn danh sách đơn hàng từ database...");
        return null;
    }
}
