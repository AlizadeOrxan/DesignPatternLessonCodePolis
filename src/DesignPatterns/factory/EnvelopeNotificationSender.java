package DesignPatterns.factory;

public class EnvelopeNotificationSender implements Notification {

    @Override
    public void send() {
        System.out.println("Mektub gonderilir Goyerchinle");
    }
}
