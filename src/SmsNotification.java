public class SmsNotification implements NotificationChannel{
    @Override
    public void send(Event event) {
        System.out.println("Sms is sent to " +event.getUser().getEmail() + "  : " +event.getMessage());
    }
}
