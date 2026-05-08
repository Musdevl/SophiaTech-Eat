package fr.unice.polytech.entities.restaurant;

import exception.api.InvalidUserInput;
import exception.restaurant.InvalidScheduleCapacity;
import fr.unice.polytech.utils.logger.Logger;

import java.time.LocalTime;

public class Schedule {

    /*
    Cette classe représente une plage horaire, ainsi que la capacité du restaurant
    à livrer dans cette plage horaire
     */

    private static int counter= 0;
    private final LocalTime startTime;
    private final LocalTime endTime;
    private final DayOfWeek dayOfWeek;
    private int capacity;
    private final int id;

    public Schedule(LocalTime startTime, LocalTime endTime, DayOfWeek day,int capacity){
        this.id = counter++;
        this.dayOfWeek = day;
        this.startTime = startTime;
        this.endTime = endTime;
        this.capacity = capacity;
    }

    public int getId() {
        return id;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public DayOfWeek getDayOfWeek() {
        return dayOfWeek;
    }

    public int getCapacity() {
        return capacity;
    }

    public void editCapacity(int new_capacity){

        if(new_capacity >= 0){
            Logger.moreInfo("New capacity to : " + new_capacity);
            this.capacity = new_capacity;
        }
        else{
            throw new InvalidScheduleCapacity();
        }
    }
}
