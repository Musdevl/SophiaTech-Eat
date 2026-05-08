package fr.unice.polytech.api.DTO;

public class OrderedToppingDTO {
    public double price;
    public String toppingName;

    public OrderedToppingDTO() {}

    public OrderedToppingDTO(double price, String toppingName) {
        this.price = price;
        this.toppingName = toppingName;
    }
}
