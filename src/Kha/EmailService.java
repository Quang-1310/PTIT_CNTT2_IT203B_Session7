package Kha;

public class EmailService {
    public void sentEmailConfirm(Customer customer, Order order){
        System.out.printf("Đã gửi email đến %s: Đơn hàng %s đã được tạo\n", customer.getEmail(), order.getOrderId());
    }
}
