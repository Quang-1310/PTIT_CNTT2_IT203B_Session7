package Gioi.Gioi1;

public class CreditCardPayment implements CardPayable{
    @Override
    public void paymentProccess(int amount) {
        System.out.println("Xu ly thanh toan CARD " + amount + " thanh cong");
    }
}
