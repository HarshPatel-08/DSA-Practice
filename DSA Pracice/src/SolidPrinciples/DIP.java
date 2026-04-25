package SolidPrinciples;

public class DIP {

    public static void main(String[] args) {

        MessageSender emailSender= new EmailSender();
        MessageSender smsSender= new SMSSender();
        MessageSender pushNotificationSender= new PushNotificationSender();

        NotificationService notificationService = new NotificationService(emailSender);
        notificationService.sendNotifation("Hello via Email!");
        notificationService = new NotificationService(smsSender);
        notificationService.sendNotifation("Hello via SMS!");
        notificationService = new NotificationService(pushNotificationSender);
        notificationService.sendNotifation("Hello via Push Notification!");
    }
}
interface MessageSender{
    void sendMessage(String message);
}
class EmailSender implements MessageSender{

    @Override
    public void sendMessage(String message) {
        System.out.println("Sending email: " + message);
    }
}
class SMSSender implements MessageSender{
    @Override
    public void sendMessage(String message) {
        System.out.println("Sending SMS: " + message);
    }
}
class PushNotificationSender implements MessageSender{
    @Override
    public void sendMessage(String message) {
        System.out.println("Sending push notification: " + message);
    }
}
class NotificationService{
    private final MessageSender messageSender;

    public NotificationService(MessageSender messageSender) {
        this.messageSender = messageSender;
    }

    public void sendNotifation(String message){
        messageSender.sendMessage(message);
    }
}