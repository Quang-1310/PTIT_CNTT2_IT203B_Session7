package Gioi.Gioi2;

import Kha.Order;
import Kha.Product;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Product pd1 = new Product("SP01", "Laptop", 15000000);
        Product pd2 = new Product("SP02", "Chuột", 300000);
        List<Product> productList = new ArrayList<>();
        productList.add(pd1);
        productList.add(pd2);
        Order order1 = new Order("ORD001", "Quang", productList, 10000);
        Order order2 = new Order("ORD002", "Hoàn", productList, 20000);


        OrderService serviceWithFile = new OrderService(new FileOrderRepository(), new EmailService());
        serviceWithFile.createOrder(order1, "a@example.com");


        NotificationService smsService = new SMSNotification();

        OrderService serviceWithDB = new OrderService(new DatabaseOrderRepository(), smsService);

        serviceWithDB.createOrder(order2, "0901234567");
        serviceWithDB.showAllOrders();
    }
}
