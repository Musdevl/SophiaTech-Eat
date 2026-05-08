package exception.order;

public class ScheduleCapacityExceeded extends RuntimeException {
    public ScheduleCapacityExceeded() {
        super("Schedule Capacity Exceeded");
    }
}
