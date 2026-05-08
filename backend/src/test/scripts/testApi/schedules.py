from .utils import test_api

def test_schedules():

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
    test_api(base_url + "-1/schedules", method="GET", expected_status=400)

    # Bad creation
    EMPTY_SCHEDULE = "{}"
    test_api(base_url + "0/schedules", method="POST", payload=EMPTY_SCHEDULE, expected_status=400)

    # Bad id schedule
    test_api(base_url + "0/schedules/-1", method="GET", expected_status=400)
    test_api(base_url + "0/schedules/-1", method="DELETE", expected_status=400)

    BAD_SCHEDULE = {"capacity" : -1}
    test_api(base_url + "0/schedules/0/capacity", method="PUT", payload=BAD_SCHEDULE, expected_status=400)


if __name__ == "__main__":
    print("Test Schedule Only\n")
    test_schedules()
