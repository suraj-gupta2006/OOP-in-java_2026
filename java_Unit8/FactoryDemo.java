package Unit8;
/*
Lab 2: Factory Pattern
Question
Create a Notification interface with a send(String recipient, String message)
method. Implement EmailNotification and SMSNotification classes.
Create a NotificationFactory that returns the appropriate notification
object based on a string type. Demonstrate the factory by sending an email
and an SMS.
 */
interface Notification {
    void send(String recipient, String message);
}

class EmailNotification implements Notification {
    @Override
    public void send(String recipient, String message) {
        System.out.println("Sending Email to " + recipient + ": " + message);
    }
}

class SMSNotification implements Notification {
    @Override
    public void send(String recipient, String message) {
        System.out.println("Sending SMS to " + recipient + ": " + message);
    }
}

class NotificationFactory {
    public static Notification createNotification(String type) {
        switch (type.toLowerCase()) {
            case "email": return new EmailNotification();
            case "sms":   return new SMSNotification();
            default: throw new IllegalArgumentException("Unknown notification type: " + type);
        }
    }
}

public class FactoryDemo {
    public static void main(String[] args) {
        System.out.println("Suraj Gupta");
        Notification email = NotificationFactory.createNotification("email");
        Notification sms = NotificationFactory.createNotification("sms");

        email.send("suraj@company.com", "Meeting at 10 AM");
        sms.send("9801234567", "Meeting at 10 AM");
    }
}
