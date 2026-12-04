public class SmsChannel implements NotificationChannel {
    public static final String CHANNEL_ID = "sms";

    @Override
    public String id() {
        return CHANNEL_ID;
    }

    @Override
    public void send(User user, String message) throws NotificationDeliveryException {
        if (user.getPhone() == null || user.getPhone().isBlank()) {
            throw new NotificationDeliveryException("У пользователя " + user.getName() + " не указан телефон");
        }

        System.out.println("SMS на " + user.getPhone() + " (" + user.getName() + "): " + message);
    }
}
