package Gioi.Gioi2;

class SMSNotification implements NotificationService {
    @Override
    public void send(String message, String recipient) {
        System.out.println("Gửi SMS: " + message + " đến số điện thoại " + recipient);
    }
}
