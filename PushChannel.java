public class PushChannel implements NotificationChannel {
    @Override
    public String id() {
        return "push";
    }

    @Override
    public void send(User user, String message) throws NotificationDeliveryException {
        if (user.getId() == null || user.getId().isEmpty()) {
            throw new NotificationDeliveryException("У пользователя " + user.getName() + " нет ID");
        }
        System.out.println("Push для ID " + user.getId() + " (" + user.getName() + "): " + message);
    }
}
