public class EmailNotification implements NotificationChannel{
    @Override
    public void send(Event event) {
            System.out.println("Email is sent to " +event.getUser().getEmail() + "  : " +event.getMessage());
    }
}
