package Gioi.Gioi2;

import Kha.Order;

public class OrderService {
    private OrderRepository repository;
    private NotificationService notification;

    public OrderService(OrderRepository repository, NotificationService notification) {
        this.repository = repository;
        this.notification = notification;
    }

    public void createOrder(Order order, String contact) {
        repository.save(order);
        notification.send("Đơn hàng " + order.getOrderId() + " đã được tạo", contact);
    }

    public void showAllOrders() {
        repository.findAll();
    }
}
