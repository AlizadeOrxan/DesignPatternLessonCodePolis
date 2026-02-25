package DesignPatterns.factory;

public class NotificationFactory {

    public static Notification createNotification(String letter) {
        if (letter.equalsIgnoreCase("email")){
            return new EmailNotificationSender();
        } else if (letter.equalsIgnoreCase("sms")) {
            return new SmsNotificationSender();

        } else if (letter.equalsIgnoreCase("mektub")) {
            return new EnvelopeNotificationSender();

        }else return null;
    }





}
