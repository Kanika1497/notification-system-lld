import java.util.Set;

public class User {
    private final String id;
    private final String name;
    private final String email;
    private final Set<ChannelType> selectedChannels;

    public User(String id, String name, String email, Set<ChannelType> selectedChannels) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.selectedChannels = selectedChannels;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public Set<ChannelType> getSelectedChannels() {
        return selectedChannels;
    }
}
