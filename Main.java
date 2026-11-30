import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        String annaId = "1";
        String annaName = "Анна";
        String annaEmail = "anna@mail.ru";
        String annaPhone = null;
        Set<String> annaChannels = new HashSet<>(Arrays.asList("email", "sms"));
        User anna = new User(annaId, annaName, annaEmail, annaPhone, annaChannels);

        String borisId = "2";
        String borisName = "Борис";
        String borisEmail = "boris@mail.ru";
        String borisPhone = "+79991112233";
        Set<String> borisChannels = new HashSet<>(Arrays.asList("sms", "push"));
        User boris = new User(borisId, borisName, borisEmail, borisPhone, borisChannels);

        List<User> users = Arrays.asList(anna, boris);

        NotificationChannel email = new EmailChannel();
        NotificationChannel sms = new SmsChannel();
        NotificationChannel push = new PushChannel();

        NotificationService service = new NotificationService();

        String roomChangeTitle = "Расписание";
        String roomNumber = "304";
        Notification roomChange = new ClassroomChangeNotification(roomChangeTitle, roomNumber);
        service.broadcast(users, roomChange, Arrays.asList(email, sms));

        System.out.println();

        String deadlineTitle = "Дедлайн";
        String labName = "лабораторную № 5";
        String dueDate = "13 ноября";
        Notification deadline = new DeadlineReminderNotification(deadlineTitle, labName, dueDate);
        service.broadcast(users, deadline, Arrays.asList(email, sms, push));
    }
}
