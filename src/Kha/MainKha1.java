package Kha;

import java.util.ArrayList;
import java.util.List;

public class MainKha1 {
    public static void main(String[] args) {
        Product pd1 = new Product("SP01", "Laptop", 15000000);
        Product pd2 = new Product("SP02", "Chuột", 300000);
        Product pd3 = new Product("SP03", "Bàn phím", 500000);
        Product pd4 = new Product("SP04", "Tai nghe", 500000);
        System.out.printf("Đã thêm sản phẩm: %s, %s\n", pd1.getProductId(), pd2.getProductId());

        Customer customer = new Customer("Nguyễn Văn A", "a@example.com", "Hà Nội");
        System.out.println("Đã thêm khách hàng");

        List<Product> productList = new ArrayList<>();
        productList.add(pd1);
        productList.add(pd2);
        productList.add(pd2);

        List<Product> productList2 = new ArrayList<>();
        productList2.add(pd3);
        productList2.add(pd4);

        OrderCalculator orderCalculator = new OrderCalculator(new NoDiscount());


        double total =  orderCalculator.caculateOrder(productList);

        Order order = new Order("ORD001", customer.getFullName(), productList, total);
        System.out.printf("Đơn hàng %s đã được tạo\n", order.getOrderId());
        System.out.printf("Tổng tiền %f\n", total);

        OrderRepository or = new OrderRepository();
        or.saveOrder(order);
        System.out.printf("Đã lưu đơn hàng %s\n", order.getOrderId());

        EmailService emailService = new EmailService();
        emailService.sentEmailConfirm(customer, order);


        OrderCalculator calc1 = new OrderCalculator(new PercentageDiscount());
        double result1 = calc1.caculateOrder(productList2);
        System.out.printf("Số tiền sau giảm %f\n", result1);

        OrderCalculator calc2 = new OrderCalculator(new FixedDiscount());
        double result2 = calc2.caculateOrder(productList2);
        System.out.printf("Số tiền sau giảm %f\n", result2);


        OrderCalculator calc3 = new OrderCalculator(new NoDiscount());
        double result3 = calc3.caculateOrder(productList2);
        System.out.printf("Số tiền sau giảm %f\n", result3);


        OrderCalculator calc4 = new OrderCalculator(new HolidayDiscount());
        double result4 = calc4.caculateOrder(productList2);
        System.out.printf("Số tiền sau giảm %f\n", result4);


    }
}
