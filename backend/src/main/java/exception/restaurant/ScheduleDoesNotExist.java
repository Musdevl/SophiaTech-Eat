package exception.restaurant;

public class ScheduleDoesNotExist extends RuntimeException {
    public ScheduleDoesNotExist() {
        super("Schedule Does Not Exist");
    }
}
