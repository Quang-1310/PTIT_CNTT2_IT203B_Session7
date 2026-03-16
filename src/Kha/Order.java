package Kha;

import java.util.List;

public class Order {
    private String orderId;
    private String customerName;
    private List<Product> productList;
    private double total;

    public Order(String orderId, String customerName, List<Product> productList, double total) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.productList = productList;
        this.total = total;
    }

    public String getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public List<Product> getProductList() {
        return productList;
    }

    public double getTotal() {
        return total;
    }
}
