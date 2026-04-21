import java.util.Set;

// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static void main(String[] args) {
        //User will receive notification through selected notification channel
        //User can choose notification channel
        //Order service should send notification
        //System should be extensible

        User user1=new User("1","John Doe","john@gmail.com", Set.of(ChannelType.EMAIL,ChannelType.PUSH,ChannelType.SMS));
        OrderService orderservice=new OrderService();
        NotificationObserver observer=new NotificationService();

        orderservice.addObserver(observer);
        orderservice.orderPlaced(user1);



    }
}