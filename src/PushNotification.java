public class PushNotification implements NotificationChannel{
    @Override
    public void send(Event event) {
        System.out.println("Push Notification is sent to " +event.getUser().getEmail() + "  : " +event.getMessage());
    }
}
