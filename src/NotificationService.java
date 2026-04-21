import java.util.HashMap;
import java.util.Map;

public class NotificationService implements NotificationObserver{

    Map<ChannelType,NotificationChannel> mappedChannel;

    public NotificationService() {
        mappedChannel=new HashMap<>();
        mappedChannel.put(ChannelType.EMAIL,new EmailNotification());
        mappedChannel.put(ChannelType.PUSH,new PushNotification());
        mappedChannel.put(ChannelType.SMS,new SmsNotification());

    }

    @Override
    public void update(Event event) {
       User user=event.getUser();

       for(ChannelType type : user.getSelectedChannels()){
           NotificationChannel channel=mappedChannel.get(type);
           channel.send(event);
       }
    }
}
