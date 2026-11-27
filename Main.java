import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        User anna = new User(
                "1",
                "Анна",
                "anna@mail.ru",
                null,
                new HashSet<>(Arrays.asList("email", "sms"))
        );

        User boris = new User(
                "2",
                "Борис",
                "boris@mail.ru",
                "+79991112233",
                new HashSet<>(Arrays.asList("sms", "push"))
        );

        List<User> users = Arrays.asList(anna, boris);

        NotificationChannel email = new EmailChannel();
        NotificationChannel sms = new SmsChannel();
        NotificationChannel push = new PushChannel();

        NotificationService service = new NotificationService();

        Notification roomChange = new ClassroomChangeNotification("Расписание", "304");
        service.broadcast(users, roomChange, Arrays.asList(email, sms));

        System.out.println();

        Notification deadline = new DeadlineReminderNotification("Дедлайн", "лабораторную № 5", "13 ноября");
        service.broadcast(users, deadline, Arrays.asList(email, sms, push));
    }
}
