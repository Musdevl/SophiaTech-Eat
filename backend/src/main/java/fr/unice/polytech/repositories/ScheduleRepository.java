package fr.unice.polytech.repositories;
import fr.unice.polytech.entities.restaurant.Restaurant;
import fr.unice.polytech.entities.restaurant.Schedule;

import java.util.Optional;

public class ScheduleRepository extends AbstractRepository<Integer, Schedule> {
    public Optional<Schedule> getById(int scheduleId) {
        Schedule schedule = repository.get(scheduleId);
        return Optional.ofNullable(schedule); // Utiliser ofNullable au lieu de of pour catch correctement
    }

    public void add(Schedule s){
        repository.put(s.getId(), s);
    }
}
