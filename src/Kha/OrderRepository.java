package Kha;

import java.util.ArrayList;
import java.util.List;

public class OrderRepository {
    public static List<Order> orderList = new ArrayList<>();
    public void saveOrder(Order order){
        orderList.add(order);
    }
}
