public class DeadlineReminderNotification extends Notification {
    private String workName;
    private String dueDate;

    public DeadlineReminderNotification(String title, String workName, String dueDate) {
        super(title);
        this.workName = workName;
        this.dueDate = dueDate;
    }

    @Override
    protected String formatBody() {
        return "Сдать " + workName + " до " + dueDate;
    }
}
