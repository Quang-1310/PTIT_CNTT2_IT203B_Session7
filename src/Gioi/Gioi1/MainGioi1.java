package Gioi.Gioi1;

public class MainGioi1 {
    public static void main(String[] args) {
        PaymentProcessor processor = new PaymentProcessor();
        PaymentMethod momo = new MomoPayment();
        processor.process(momo, 100000);

        PaymentMethod credit = new CreditCardPayment();
        processor.process(credit,2000000);

        PaymentMethod cod = new CODPayment();
        processor.process(cod, 300000);
    }
}
