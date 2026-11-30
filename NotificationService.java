import java.util.List;

public class NotificationService {
    public void broadcast(List<User> users, Notification notification, List<NotificationChannel> channels) {
        String text = notification.format();

        for (User user : users) {
            for (NotificationChannel channel : channels) {
                if (!user.isNotificationEnabled(channel.id())) {
                    System.out.println("Пропущено (" + channel.id() + ", " + user.getName() + ")");
                    continue;
                }

                try {
                    channel.send(user, text);
                } catch (NotificationDeliveryException exception) {
                    System.out.println(
                            "Ошибка доставки (" + channel.id() + ", " + user.getName() + "): "
                                    + exception.getMessage()
                    );
                }
            }
        }
    }
}
