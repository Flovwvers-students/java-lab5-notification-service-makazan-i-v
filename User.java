import java.util.Set;

public class User {
    private String id;
    private String name;
    private String email;
    private String phone;
    private Set<String> enabledChannels;

    public User(String id, String name, String email, String phone, Set<String> enabledChannels) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.enabledChannels = enabledChannels;
    }

    public boolean isNotificationEnabled(String channelId) {
        return enabledChannels.contains(channelId);
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }
}
