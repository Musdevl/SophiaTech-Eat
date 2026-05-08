package fr.unice.polytech.api.DTO;

public class CustomerDTO {
    public String customerName;

    public CustomerDTO(){
        // Empty Constructor for Jackson
    }

    public CustomerDTO(String customerName){
        this.customerName = customerName;
    }
}
