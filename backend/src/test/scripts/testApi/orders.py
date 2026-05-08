from .utils import test_api

def test_order():

    base_url = "http://localhost:8080/orders/"

    # Bad creation
    EMPTY_ORDER = {}
    test_api(base_url, method="POST", payload=EMPTY_ORDER, expected_status=400)

    # test ID invalide
    test_api(base_url + "-1", method="GET", expected_status=400)
if __name__ == "__main__":
    print("Test Restaurant Only\n")
    test_order()