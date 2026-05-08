package exception.restaurant;
import exception.api.InvalidUserInput;

public class InvalidScheduleCapacity extends InvalidUserInput {
    public InvalidScheduleCapacity() {
        super("Invalid Schedule Capacity");
    }
}
