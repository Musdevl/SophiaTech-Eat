package fr.unice.polytech.services;

import exception.restaurant.InvalidTimeRangeException;
import exception.restaurant.ScheduleDoesNotExist;
import fr.unice.polytech.entities.restaurant.DayOfWeek;
import fr.unice.polytech.entities.restaurant.Restaurant;
import fr.unice.polytech.entities.restaurant.Schedule;
import fr.unice.polytech.repositories.ScheduleRepository;

import java.time.Duration;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

public class ScheduleService {

    private final RestaurantService restaurantService;
    private final static ScheduleRepository scheduleRepository = new ScheduleRepository();

    public ScheduleService(){
        this.restaurantService = new RestaurantService();
    }


    public List<Integer> getSchedules(int restaurantId) {
       return restaurantService.getRestaurant(restaurantId).getSchedules();
    }

    public LocalTime convertInsToLocalTime(int hour, int minute){
        return LocalTime.of(hour, minute);
    }

    public void addSchedule(int restaurantId, int startHour, int startMinutes, int endHour, int endMinutes, DayOfWeek dayOfWeek, int capacity) {
        Restaurant restaurant = restaurantService.getRestaurant(restaurantId);

        LocalTime start = convertInsToLocalTime(startHour, startMinutes);
        LocalTime end = convertInsToLocalTime(endHour, endMinutes);

        // Normalisation de l'ordre
        LocalTime[] normalizedTimes = normalizeTimeRange(start, end);
        start = normalizedTimes[0];
        end = normalizedTimes[1];

        validateTimeRange(start, end);
        checkForConflicts(restaurant, start, end, dayOfWeek);

        generateSchedules(restaurant, start, end, dayOfWeek, capacity);
        restaurantService.updateRestaurant(restaurant);
        

    }


    private LocalTime[] normalizeTimeRange(LocalTime start, LocalTime end) {
        if (start.isAfter(end)) {
            return new LocalTime[]{end, start};
        }
        return new LocalTime[]{start, end};
    }

    private void validateTimeRange(LocalTime start, LocalTime end) {
        long minutes = Duration.between(start, end).toMinutes();
        if (minutes % 30 != 0) {
            throw new InvalidTimeRangeException("Le créneau est invalide, il doit être un multiple de 30 minutes.");
        }
    }

    private void checkForConflicts(Restaurant restaurant, LocalTime start, LocalTime end, DayOfWeek day) {
        for (int s_id : restaurant.getSchedules()) {
            Schedule s = getSchedule(s_id, restaurant.getId());
            if (isOverlapping(s, start, end, day)) {
                throw new InvalidTimeRangeException("Horaire en conflit avec un créneau existant.");
            }
        }
    }

    private void generateSchedules(Restaurant restaurant, LocalTime start, LocalTime end, fr.unice.polytech.entities.restaurant.DayOfWeek day, int capacity) {
        LocalTime currentStart = start;
        while (!currentStart.plusMinutes(30).isAfter(end)) {
            LocalTime currentEnd = currentStart.plusMinutes(30);
            Schedule newSchedule = new Schedule(currentStart, currentEnd, day, capacity);
            scheduleRepository.add(newSchedule);
            restaurant.addSchedule(newSchedule.getId());
            currentStart = currentEnd;
        }
    }

    private boolean isOverlapping(Schedule existing, LocalTime newStart, LocalTime newEnd, fr.unice.polytech.entities.restaurant.DayOfWeek dayOfWeek) {
        LocalTime existStart = existing.getStartTime();
        LocalTime existEnd   = existing.getEndTime();
        // true si les intervalles se chevauchent strictement
        return existStart.isBefore(newEnd) && newStart.isBefore(existEnd) && dayOfWeek.equals(existing.getDayOfWeek());
    }

    public void editScheduleCapacity(int restaurantId, int scheduleId, int newCapacity){
        Restaurant restaurant = restaurantService.getRestaurant(restaurantId);
        Schedule s = getSchedule(scheduleId, restaurant.getId());
        s.editCapacity(newCapacity);
    }

    public void removeSchedule(int scheduleId, int restaurantId){
        Restaurant restaurant = restaurantService.getRestaurant(restaurantId);
        restaurant.removeSchedule(scheduleId);
        scheduleRepository.remove(scheduleId);
    }

    public void decrementScheduleCapacity(int scheduleId, int restaurantId) {
        Schedule schedule = getSchedule(scheduleId, restaurantId);
        schedule.editCapacity(schedule.getCapacity() - 1);
    }

    public void incrementScheduleCapacity(int scheduleId, int restaurantId) {
        Schedule schedule = getSchedule(scheduleId, restaurantId);
        schedule.editCapacity(schedule.getCapacity() + 1);
    }

    public boolean isTimeInSchedule(int scheduleId, int restaurantId, LocalTime localTime){
        Schedule schedule = getSchedule(scheduleId, restaurantId);
        return ( !localTime.isBefore(schedule.getStartTime()) && !localTime.isAfter(schedule.getEndTime()) );
    }

    public boolean isScheduleAvailable(int scheduleId, int restaurantId) {
        Schedule schedule = getSchedule(scheduleId, restaurantId);
        return schedule.getCapacity() > 0;
    }

    public Schedule getSchedule(int scheduleId, int restaurantId){
        Optional<Schedule> s = scheduleRepository.getById(scheduleId);
        Restaurant r = restaurantService.getRestaurant(restaurantId);
        if(s.isPresent() && r.getSchedules().contains(scheduleId)) return s.get();
        throw new ScheduleDoesNotExist();
    }

    public void clearRepository(){
        scheduleRepository.clear();
    }


}