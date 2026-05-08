package fr.unice.polytech.repositories;

import java.util.HashMap;
import java.util.Optional;

public class AbstractRepository<T,U> {

    protected HashMap<T,U> repository;
    public AbstractRepository(){
        this.repository = new HashMap<>();
    }

    public void clear(){
        this.repository.clear();
    }

    public void remove(T key) {
        repository.remove(key);
    }
}
