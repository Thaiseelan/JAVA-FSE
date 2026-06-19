
interface Notification {
    void send();
}

class EmailNotification implements Notification {
    public void send() {
        System.out.println("Sending Email Notification");
    }
}
class SMSNotification implements Notification {
    public void send() {
        System.out.println("Sending SMS Notification");
    }
}
class PushNotification implements Notification {
    public void send() {
        System.out.println("Sending Push Notification");
    }

}
class NotificationFactory {
    public Notification createNotification(String type) {
        if(type.equalsIgnoreCase("email")) {
            return new EmailNotification();
        }
        else if(type.equalsIgnoreCase("sms")) {
            return new SMSNotification();
        }
        else if(type.equalsIgnoreCase("push")) {
            return new PushNotification();
        }
        return null;
    }

}

class FactoryMethodPattern {
    public static void main(String[] args) {
        NotificationFactory factory = new NotificationFactory();

        Notification notification1 =
                factory.createNotification("email");
        notification1.send();
        Notification notification2 =
                factory.createNotification("sms");
        notification2.send();

        Notification notification3 =
                factory.createNotification("push");
        notification3.send();
    }

}