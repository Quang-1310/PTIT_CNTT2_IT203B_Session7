package Kha;

import java.util.List;

public class OrderCalculator {
    private DiscountStrategy discountStrategy;

    public OrderCalculator(DiscountStrategy discountStrategy) {
        this.discountStrategy = discountStrategy;
    }
    public double caculateOrder(List<Product> productList){
        double total = 0;
        for(int i = 0; i < productList.size(); i++){
            total += productList.get(i).getPrice();
        }
        return discountStrategy.applyDiscount(total);
    }
}
