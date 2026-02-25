package DesignPatterns.factory;

public class SmsNotificationSender implements Notification {
    @Override
    public void send() {
        System.out.println("Sms gonderildi " );
    }
}
