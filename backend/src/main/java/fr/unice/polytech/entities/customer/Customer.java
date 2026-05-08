package fr.unice.polytech.entities.customer;

import fr.unice.polytech.entities.order.Order;

import java.util.ArrayList;
import java.util.List;

public class Customer {

    private final String customerName;
    private final List<Integer> history;
    private double credit;

    public Customer(String customerName){
        this.customerName = customerName;
        this.history = new ArrayList<>();
        this.credit = 0;
    }

    public void addToHistory(int orderIndex){
        this.history.add(orderIndex);
    }

    public List<Integer> getHistory(){
        return this.history;
    }

    public String getCustomerName() {
        return customerName;
    }

    public double getCredit() { return credit; }

    public void setCredit(double credit) { this.credit = credit; }

}
