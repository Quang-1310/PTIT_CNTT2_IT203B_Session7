package Gioi.Gioi1;

public class CODPayment implements CODPayable{
    @Override
    public void paymentProccess(int amount) {
        System.out.println("Xu ly thanh toan COD " + amount + " thanh cong");
    }
}
