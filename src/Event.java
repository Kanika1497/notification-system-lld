public class Event {
    private final EventType type;
    private final User user;
    private final String message;

    public Event(EventType type, User user, String message) {
        this.type = type;
        this.user = user;
        this.message = message;
    }

    public EventType getType() {
        return type;
    }

    public User getUser() {
        return user;
    }

    public String getMessage() {
        return message;
    }
}
