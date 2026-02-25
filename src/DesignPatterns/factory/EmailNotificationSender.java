package DesignPatterns.factory;

public class EmailNotificationSender implements Notification {
    @Override
    public void send() {
        System.out.println("Email gonderildi");
    }
}
