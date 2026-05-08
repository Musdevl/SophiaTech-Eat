from .utils import test_api
def test_dishes():

    base_url = "http://localhost:8080/restaurants/"

    # Duplicate restaurant
    GOOD_RESTAURANT = {
        "name": "Le Gourmet Parisien",
        "owner": "Camille Dupont",
        "address": "24 Rue Lafayette",
        "establishmentType": "RESTAURANT",
        "cookingType": "FRENCH",
        "picture": "https://images.unsplash.com/photo-1529042410759-befb1204b468"
    }

    test_api(base_url + "create", method="POST", payload=GOOD_RESTAURANT, expected_status=201)


    # bad id restaurant
    test_api(base_url + "-1/dishes", method="GET", expected_status=200)

    # Bad creation
    EMPTY_DISH = {}
    test_api(base_url + "0/dishes", method="POST", payload=EMPTY_DISH, expected_status=400)

    # Bad id dish
    test_api(base_url + "dishes/-1", method="GET", expected_status=400)

    # Edit a non existing dish
    good_dish = {"name": "Pizza Margherita", "price": 10.50, "toppings": {"mozzarella": 1}, "diet": ["VEGETARIAN"], "dishType": "MAINCOURSE", "dishSubType": "PIZZA", "picture":"https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRvobfC28PsbBwa37yTCjM-_fyRrBAsYFaSNQ&s"}
    test_api(base_url + "0/dishes/-1", method="PUT", payload=good_dish, expected_status=400)



if __name__ == "__main__":
    print("Test dishes Only\n")
    test_dishes()
