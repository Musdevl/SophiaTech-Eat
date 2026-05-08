package fr.unice.polytech.api.DTO;

import fr.unice.polytech.entities.restaurant.DayOfWeek;

import java.time.LocalTime;

public class ScheduleDTO {

    public int id;
    public int restaurantId;
    public LocalTime startTime;
    public LocalTime endTime;
    public String dayOfWeek;
    public int capacity;

    // Constructeur vide requis par Jackson
    public ScheduleDTO() {}

    public ScheduleDTO(int id, int restaurantId, LocalTime startTime, LocalTime endTime, String dayOfWeek, int capacity) {
        this.id = id;
        this.restaurantId = restaurantId;
        this.startTime = startTime;
        this.endTime = endTime;
        this.dayOfWeek = dayOfWeek;
        this.capacity = capacity;
    }

}
