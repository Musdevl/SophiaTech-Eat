from testApi.dishes import test_dishes
from testApi.orders import test_order
from testApi.restaurants import test_restaurant
from testApi.schedules import test_schedules
from testApi.customers import test_customer

if __name__ == "__main__":
    print("\n" + "="*15)
    print("TESTS API - localhost:8080")
    print("="*15)

    test_restaurant()
    print("\n"*2)

    test_schedules()
    print("\n"*2)

    test_order()
    print("\n"*2)

    test_dishes()
    print("\n"*2)

    test_customer()
    print("\n"*2)



    print("="*15)
    print("TESTS TERMINÉS")
    print("="*15)
