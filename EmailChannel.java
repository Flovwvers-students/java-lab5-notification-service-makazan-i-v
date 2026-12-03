public class EmailChannel implements NotificationChannel {
    public static final String CHANNEL_ID = "email";

    @Override
    public String id() {
        return CHANNEL_ID;
    }

    @Override
    public void send(User user, String message) throws NotificationDeliveryException {
        if (user.getEmail() == null || user.getEmail().isBlank()) {
            throw new NotificationDeliveryException("У пользователя " + user.getName() + " не указан email");
        }

        System.out.println("Email на " + user.getEmail() + " (" + user.getName() + "): " + message);
    }
}
