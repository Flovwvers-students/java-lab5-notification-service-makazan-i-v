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
        Set<String> annaChannels = new HashSet<>(Arrays.asList(EmailChannel.CHANNEL_ID, SmsChannel.CHANNEL_ID));
        User anna = new User(annaId, annaName, annaEmail, annaPhone, annaChannels);

        String borisId = "2";
        String borisName = "Борис";
        String borisEmail = "boris@mail.ru";
        String borisPhone = "+79991112233";
        Set<String> borisChannels = new HashSet<>(Arrays.asList(SmsChannel.CHANNEL_ID, PushChannel.CHANNEL_ID));
        User boris = new User(borisId, borisName, borisEmail, borisPhone, borisChannels);

        List<User> users = Arrays.asList(anna, boris);

        NotificationChannel emailChannel = new EmailChannel();
        NotificationChannel smsChannel = new SmsChannel();
        NotificationChannel pushChannel = new PushChannel();

        NotificationService service = new NotificationService();

        String roomChangeTitle = "Расписание";
        String roomNumber = "304";
        Notification roomChange = new ClassroomChangeNotification(roomChangeTitle, roomNumber);
        List<NotificationChannel> firstScenarioChannels = Arrays.asList(emailChannel, smsChannel);
        service.broadcast(users, roomChange, firstScenarioChannels);

        System.out.println();

        String deadlineTitle = "Дедлайн";
        String workName = "лабораторную № 5";
        String dueDate = "13 ноября";
        Notification deadline = new DeadlineReminderNotification(deadlineTitle, workName, dueDate);
        List<NotificationChannel> secondScenarioChannels = Arrays.asList(emailChannel, smsChannel, pushChannel);
        service.broadcast(users, deadline, secondScenarioChannels);
    }
}
