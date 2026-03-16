package Kha;

public class PercentageDiscount implements DiscountStrategy{
    @Override
    public double applyDiscount(double totalAmount) {
        return (totalAmount - (totalAmount * 0.1));
    }
}
