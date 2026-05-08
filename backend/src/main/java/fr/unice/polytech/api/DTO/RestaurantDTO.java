package fr.unice.polytech.api.DTO;

public class RestaurantDTO {

    public String name;
    public String address;
    public String owner;
    public String establishmentType;
    public String cookingType;
    public String picture;

    public RestaurantDTO(){
        // Empty constructor for Jackson
    }

    public RestaurantDTO(String name, String address, String owner, String establishmentType, String cookingType, String picture) {
        this.name = name;
        this.address = address;
        this.owner = owner;
        this.establishmentType = establishmentType;
        this.cookingType = cookingType;
        this.picture = picture;
    }
}
