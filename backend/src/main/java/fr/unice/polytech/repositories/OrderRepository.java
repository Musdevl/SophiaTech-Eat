package fr.unice.polytech.repositories;

import fr.unice.polytech.entities.order.Order;

import java.util.Optional;

public class OrderRepository extends AbstractRepository<Integer, Order> {

    public Optional<Order> getById(int orderId){
        return Optional.ofNullable(repository.get(orderId));
    }

    public void add(Order order) {
        repository.put(order.getId(), order);
    }
}
