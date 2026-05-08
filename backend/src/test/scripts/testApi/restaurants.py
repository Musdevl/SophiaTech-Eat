from .utils import test_api

def test_restaurant():

    base_url = "http://localhost:8080/restaurants/"

    # invalid test ID
    test_api(base_url + "-1", method="GET", expected_status=400)

    # invalid owner
    test_api(base_url + "owner/JeSuisUnUtilisateurQuiNexistePas/restaurants", method="GET", expected_status=200)

    # Bad creation
    EMPTY_RESTAURANT = {}
    test_api(base_url + "create", method="POST", payload=EMPTY_RESTAURANT, expected_status=400)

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
    test_api(base_url + "create", method="POST", payload=GOOD_RESTAURANT, expected_status=409)



if __name__ == "__main__":
    print("Test Restaurant Only\n")
    test_restaurant()
