import java.util.ArrayList;
import java.util.List;

public class OrderService implements EventPublisher{
    List<NotificationObserver> list=new ArrayList<>();
    @Override
    public void addObserver(NotificationObserver observer) {
        list.add(observer);
    }

    @Override
    public void removeObserver(NotificationObserver observer) {
    }
    @Override
    public void notifyObserver(Event event){
        for(NotificationObserver observer : list){
            observer.update(event);
        }
    }

    public void orderPlaced(User user){
        Event event1= new Event(EventType.ORDER_CREATED,user,"Order is created ");
        notifyObserver(event1);
    }
}
