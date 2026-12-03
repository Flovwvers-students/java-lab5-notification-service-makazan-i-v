public class PushChannel implements NotificationChannel {
    public static final String CHANNEL_ID = "push";

    @Override
    public String id() {
        return CHANNEL_ID;
    }

    @Override
    public void send(User user, String message) throws NotificationDeliveryException {
        if (user.getId() == null || user.getId().isBlank()) {
            throw new NotificationDeliveryException("У пользователя " + user.getName() + " не указан ID");
        }

        System.out.println("Push для ID " + user.getId() + " (" + user.getName() + "): " + message);
    }
}
