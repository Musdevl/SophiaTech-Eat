package fr.unice.polytech.services;

import exception.customer.CustomerAlreadyExists;
import exception.customer.CustomerDoesNotExist;
import fr.unice.polytech.api.Env;
import fr.unice.polytech.api.HttpUtils;
import fr.unice.polytech.entities.customer.Customer;
import fr.unice.polytech.repositories.CustomerRepository;
import fr.unice.polytech.utils.factory.CustomerFactory;
import fr.unice.polytech.utils.logger.Logger;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CustomerService {

    private final CustomerFactory customerFactory = new CustomerFactory();
    private final static CustomerRepository customerRepository = new CustomerRepository();

    public void addOrderToHistory(int orderId, String customerName){
        Logger.log("Adding order to history, user : " + customerName + " with order id : " + orderId);
        getCustomer(customerName).addToHistory(orderId);
    }

    public void createCustomerIfNotExist(String userId){
        try {
            this.getCustomer(userId);
            Logger.log("Customer exist with name : " + userId);
        } catch (CustomerDoesNotExist e) {
            //Si le userId existe déjà, alors le customer n'est pas créé et l'utilisateur sera prévenu d'une re-saisie
            Customer customer = this.createCustomer(userId);
            this.addCustomer(customer);
            Logger.log("Customer created with name : " + userId);
        }
    }

    public List<Integer> getCustomerHistory(String customerName){
        Optional<Customer> customer = customerRepository.getById(customerName);

        if (customer.isEmpty()) {
            throw new CustomerDoesNotExist();
        }
        return customer.get().getHistory();
    }

    public List<String> getCustomerOrdersHistory(String customerName) throws Exception {
        List<Integer> orderIds = getCustomerHistory(customerName);
        List<String> orders = new ArrayList<>();
        Logger.log("Get customer history for customer " + customerName);

        for(int orderId : orderIds){
            String url = Env.get("ORDER_SERVICE_URL") + "orders/" + orderId;
            String orderJson = HttpUtils.getJson(url);
            orders.add(orderJson);
            Logger.moreInfo("Get the order with id : " + orderId);
        }
        if(orders.isEmpty()){
            Logger.moreInfo("There is no history for this customer ");
        }
        return orders;
    }

    public Customer createCustomer(String customerName) {
        Optional<Customer> customer = customerRepository.getById(customerName);
        Logger.log("Creating customer : " + customerName);
        if (customer.isPresent()) {
            Logger.log("Customer already exists : " + customerName);
            throw new CustomerAlreadyExists();
        }
        Customer c = customerFactory.create(customerName);
        customerRepository.add(c);
        return c;
    }

    public void addCustomer(Customer customer) {
        customerRepository.add(customer);
    }

    public Customer getCustomer(String customerName){
        Optional<Customer> c = customerRepository.getById(customerName);
        Logger.log("Get customer with name : " + customerName);
        if (c.isPresent()) {
            Logger.moreInfo("Found customer object");
            return c.get();
        }
        Logger.moreInfo("No customer found with this name");
        throw new CustomerDoesNotExist();
    }

    public void setCredit(String customerName, double credit){
        Optional<Customer> c = customerRepository.getById(customerName);
        Logger.log("Set customer with name : " + customerName);
        if (c.isPresent()) {
            Logger.moreInfo("Found customer object");
            c.get().setCredit(credit);
            customerRepository.update(c.get());
            return;
        }
        Logger.moreInfo("No customer found with this name");
        throw new CustomerDoesNotExist();
    }

    public void clearRepository(){
        customerRepository.clear();
    }
}
