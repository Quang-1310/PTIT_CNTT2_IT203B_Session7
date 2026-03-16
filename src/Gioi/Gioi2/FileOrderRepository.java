package Gioi.Gioi2;

import Kha.Order;

import java.util.List;

public class FileOrderRepository implements OrderRepository{
    @Override
    public void save(Order order) {
        System.out.println("Lưu đơn hàng vào file: " + order.getOrderId());
    }

    @Override
    public List<Order> findAll() {
        System.out.println("Đang đọc danh sách đơn hàng từ file...");
        return null;
    }
}
