public interface EventPublisher {
    void addObserver(NotificationObserver observer);
    void removeObserver(NotificationObserver observer);
    void notifyObserver(Event event);
}
