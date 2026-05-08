package fr.unice.polytech.repositories;

import fr.unice.polytech.entities.customer.Customer;
import fr.unice.polytech.utils.logger.Logger;

import java.util.*;

public class CustomerRepository extends AbstractRepository<String, Customer> {

    public Optional<Customer> getById(String customerName) {
        return Optional.ofNullable(repository.get(customerName));
    }

    public void update(Customer c){
        repository.put(c.getCustomerName(), c);
        // À l'avenir, lorsqu'on ne travaillera plus en mémoire, mais en base de donnée,
        // il va falloir que le repository s'occupe également d'écrire, et pas que de lire.
    }

    public void add(Customer customer) {
        Logger.moreInfo("Add customer to repo with name = " + customer.getCustomerName());
        repository.putIfAbsent(customer.getCustomerName(), customer);
    }
}
