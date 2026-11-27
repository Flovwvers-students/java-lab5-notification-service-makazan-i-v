public class EmailChannel implements NotificationChannel {
    @Override
    public String id() {
        return "email";
    }

    @Override
    public void send(User user, String message) throws NotificationDeliveryException {
        if (user.getEmail() == null || user.getEmail().isEmpty()) {
            throw new NotificationDeliveryException("У пользователя " + user.getName() + " не указан email");
        }
        System.out.println("Email на " + user.getEmail() + " (" + user.getName() + "): " + message);
    }
}
