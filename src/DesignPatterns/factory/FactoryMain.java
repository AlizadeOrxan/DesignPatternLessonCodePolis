package DesignPatterns.factory;

public class FactoryMain {
    public static void main(String[] args) {


        NotificationFactory nf = new NotificationFactory();

        Notification email = NotificationFactory.createNotification("email");
        Notification sms = NotificationFactory.createNotification("sms");
        Notification mektub = NotificationFactory.createNotification("mektub");

        email.send();
        sms.send();
        mektub.send();


    }
}
