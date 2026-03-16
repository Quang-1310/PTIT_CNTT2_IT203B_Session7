package Gioi.Gioi1;

public class MomoPayment implements EWalletPayable{
    @Override
    public void paymentProccess(int amount) {
        System.out.println("Xu ly thanh toan MOMO " + amount + " thanh cong");
    }
}
