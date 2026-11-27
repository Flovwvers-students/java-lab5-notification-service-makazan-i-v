public class ClassroomChangeNotification extends Notification {
    private String room;

    public ClassroomChangeNotification(String title, String room) {
        super(title);
        this.room = room;
    }

    @Override
    protected String formatBody() {
        return "Пара перенесена в аудиторию " + room;
    }
}
