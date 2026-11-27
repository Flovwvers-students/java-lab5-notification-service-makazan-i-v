public class SmsChannel implements NotificationChannel {
    @Override
    public String id() {
        return "sms";
    }

    @Override
    public void send(User user, String message) throws NotificationDeliveryException {
        if (user.getPhone() == null || user.getPhone().isEmpty()) {
            throw new NotificationDeliveryException("У пользователя " + user.getName() + " не указан телефон");
        }
        System.out.println("SMS на " + user.getPhone() + " (" + user.getName() + "): " + message);
    }
}
