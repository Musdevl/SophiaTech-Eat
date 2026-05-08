package fr.unice.polytech.utils.factory;

import fr.unice.polytech.entities.customer.Customer;
import fr.unice.polytech.utils.logger.Logger;

public class CustomerFactory {

    public Customer create(String customerName) {
        Logger.moreInfo("New CUSTOMER : name = " + customerName);
        return new Customer(customerName);
    }
}
