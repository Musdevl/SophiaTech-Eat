package fr.unice.polytech.unit_test.entities.restaurant;

import exception.api.InvalidUserInput;
import exception.restaurant.InvalidScheduleCapacity;
import fr.unice.polytech.entities.restaurant.DayOfWeek;
import fr.unice.polytech.entities.restaurant.Schedule;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.*;

class ScheduleTest {

    private Schedule schedule;

    @BeforeEach
    void setUp() {
        schedule = new Schedule(LocalTime.of(12, 0), LocalTime.of(13,0), DayOfWeek.MONDAY, 5);
    }

    @Test
    void testEditCapacity() {
        int correctNewCapacity = 10;
        schedule.editCapacity(correctNewCapacity);
        assertEquals(correctNewCapacity, schedule.getCapacity());

        int incorrectNewCapacity = -2;
        assertThrows(InvalidScheduleCapacity.class, () -> schedule.editCapacity(incorrectNewCapacity));
        assertEquals(correctNewCapacity, schedule.getCapacity());
    }

}
