from .utils import test_api

def test_customer():

    base_url = "http://localhost:8080/customers/"

    # Test Invalid Customer creation
    EMPTY_CUSTOMER = {}
    test_api(base_url, method="POST", payload=EMPTY_CUSTOMER, expected_status=400)

    test_api(base_url, method="POST", payload={"customerName":"Deyann"}, expected_status=201)

    # Test Invalid Customer Id when retrieving customer informations
    test_api(base_url + "-1", method="GET", expected_status=400)

    # Test Invalid Customer Id when adding order to history
    test_api(base_url + "-1/order-history", method="POST", payload={"orderId":0}, expected_status=400)

    # Test ID Invalid Body when adding to history
    test_api(base_url + "Testeur/order-history", method="POST", payload={}, expected_status=400)

if __name__ == "__main__":
    print("Test Customers Only\n")
    test_customer()