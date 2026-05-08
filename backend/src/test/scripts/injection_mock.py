import requests

def test_api(url, method="GET", payload=None, expected_status=200):
    """Teste un endpoint API de maniere simple"""
    try:
        # Envoyer la requete
        if method == "GET":
            response = requests.get(url)
        elif method == "POST":
            response = requests.post(url, json=payload)
        elif method == "PUT":
            response = requests.put(url, json=payload)
        elif method == "DELETE":
            response = requests.delete(url)

        # Verifier le statut
        if response.status_code == expected_status:
            print(f"[SUCCESS] {method} {url} - OK (Status: {response.status_code})")
            print(f"  Reponse: {response.text}\n")
            return True
        else:
            print(f"[ERROR] {method} {url} - Erreur {response.status_code}")
            print(f"  Reponse: {response.text}\n")
            return False

    except Exception as e:
        print(f"[ERROR] {method} {url} - Erreur: {e}")
        return False


# ----------------------------------------------------------
# ---------------------- INSERT MOCK ------------------------
# ----------------------------------------------------------

def inject_mock_restaurant_data():
    base = "http://localhost:8080/restaurants"

    print("\n=== INSERTION DES RESTAURANTS ===\n")

    restaurants = [
        {
            "name": "New York Grill",
            "owner": "John Carter",
            "address": "12 Broadway, NYC",
            "establishmentType": "RESTAURANT",
            "cookingType": "AMERICAN",
            "picture": "https://images.unsplash.com/photo-1550547660-d9450f859349"
        },
        {
            "name": "Pizzeria Bella Napoli",
            "owner": "Marco Rossi",
            "address": "Via Roma 45",
            "establishmentType": "RESTAURANT",
            "cookingType": "ITALIAN",
            "picture": "https://dynamic-media-cdn.tripadvisor.com/media/photo-o/27/d5/bb/74/lounge.jpg?w=900&h=500&s=1"
        },
        {
            "name": "Trattoria Da Marco",
            "owner": "Marco Rossi",
            "address": "Corso Italia 12",
            "establishmentType": "RESTAURANT",
            "cookingType": "ITALIAN",
            "picture": "https://bestrestaurantsparis.com/wp-content/uploads/2024/04/d04a888ab8dee58d257ba35566e52dfe_orig_format.jpg"
        },
        {
            "name": "Le Gourmet Parisien",
            "owner": "Camille Dupont",
            "address": "24 Rue Lafayette",
            "establishmentType": "RESTAURANT",
            "cookingType": "FRENCH",
            "picture": "https://images.unsplash.com/photo-1529042410759-befb1204b468"
        }
    ]

    # CREATE RESTAURANTS
    for r in restaurants:
        test_api(f"{base}/create", "POST", r, 201)

    print("\n=== INSERTION DES PLATS ===\n")

    # Mock dishes for each restaurant
    dishes_per_restaurant = [
        # Restaurant 0 : American
        [
            {"name": "Classic Burger", "price": 12.90, "toppings": {"cheese": 1}, "diet": [], "dishType": "MAINCOURSE", "dishSubType": "BURGER", "picture":"https://www.socopa.fr/wp-content/uploads/2025/03/smash-burger.jpg"},
            {"name": "BBQ Ribs", "price": 18.50, "toppings": {}, "diet": [], "dishType": "MAINCOURSE", "dishSubType": "MEAT", "picture":"https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTLNqPeFCoO9IDrOPcY7IKneqfHmHQpZyYsgQ&s"},
            {"name": "Cheesecake", "price": 6.50, "toppings": {}, "diet": [], "dishType": "DESERT", "dishSubType": "CAKE", "picture":"https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSuldgebLVyxqPngR2eG32YKpJG5t_uUFjW7A&s"},
            {"name": "Chicken Wings", "price": 9.00, "toppings": {}, "diet": [], "dishType": "STARTER", "dishSubType": "MEAT", "picture":"https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcR8JlWGheIlfIzO0ZIpLn2C5XHp5BQOQwRlww&s"},
        ],
        # Restaurant 1 : Italian
        [
            {"name": "Pizza Margherita", "price": 10.50, "toppings": {"mozzarella": 1}, "diet": ["VEGETARIAN"], "dishType": "MAINCOURSE", "dishSubType": "PIZZA", "picture":"https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRvobfC28PsbBwa37yTCjM-_fyRrBAsYFaSNQ&s"},
            {"name": "Spaghetti Carbonara", "price": 12.00, "toppings": {}, "diet": [], "dishType": "MAINCOURSE", "dishSubType": "PASTA", "picture":"https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSPSi0trCfR2xYQVkUw3F8t-GVj-Cr14F7ZlA&s"},
            {"name": "Tiramisu", "price": 5.50, "toppings": {}, "diet": [], "dishType": "DESERT", "dishSubType": "CAKE", "picture":"https://images.ctfassets.net/1p5r6txvlxu4/1fixE1EZE9rtTHR8h4zjad/19c20cff2edbe3c729c863197147092a/Galbani_Veritable_Tiramisu_opt2.jpg?w=768&h=541&fm=webp&q=100&fit=fill&f=center"},
            {"name": "Bruschetta", "price": 6.00, "toppings": {}, "diet": ["VEGETARIAN"], "dishType": "STARTER", "dishSubType": "BREAD", "picture":"https://images.ctfassets.net/1p5r6txvlxu4/3TWx0eaf4WS5L8HgJIzEon/2ea11a850637c398be0f28e74546e928/Image1-4.jpg?w=768&h=541&fm=webp&q=100&fit=fill&f=center"},
        ],
        # Restaurant 2 : Italian (Marco 2)
        [
            {"name": "Penne Arrabiata", "price": 11.00, "toppings": {}, "diet": ["VEGAN"], "dishType": "MAINCOURSE", "dishSubType": "PASTA", "picture":"https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcS019-HD-FpnU5U9q83LDIIVUyy2H25ptkU9w&s"},
            {"name": "Lasagna", "price": 13.50, "toppings": {}, "diet": [], "dishType": "MAINCOURSE", "dishSubType": "PASTA", "picture":"https://assets.tmecosys.com/image/upload/t_web_rdp_recipe_584x480_1_5x/img/recipe/ras/Assets/69EE02DA-213D-44A2-8B08-A590225B221B/Derivates/F40AD961-73B3-4E31-BC0F-A173E296F841.jpg"},
            {"name": "Gelato", "price": 4.50, "toppings": {}, "diet": [], "dishType": "DESERT", "dishSubType": "ICECREAM", "picture": "https://www.allrecipes.com/thmb/PtCUwIZ8gKLFlVfDAxhHhr_wrU8=/1500x0/filters:no_upscale():max_bytes(150000):strip_icc()/55609-gelato-VAT-002-2x1-6f2fdae0608c4626ad1484e0d9ff6eda.jpg"},
            {"name": "Caprese Salad", "price": 7.00, "toppings": {}, "diet": ["VEGETARIAN"], "dishType": "STARTER", "dishSubType": "SALAD", "picture":"https://i2.wp.com/www.downshiftology.com/wp-content/uploads/2019/07/Caprese-Salad-main-1.jpg"},
        ],
        # Restaurant 3 : French
        [
            {"name": "Boeuf Bourguignon", "price": 17.50, "toppings": {}, "diet": [], "dishType": "MAINCOURSE", "dishSubType": "MEAT", "picture":"https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTgIlq4eVZCLkDm02JrniQ7chZpNMXPAF1CfA3ll1H2P3F02NG0TWoCViWDCKgHdDI8EJqK2bCo0hAxhmFQOF41op-CZDffv1gbtx_vR4w&s=10"},
            {"name": "Soupe a l'oignon", "price": 6.50, "toppings": {}, "diet": [], "dishType": "STARTER", "dishSubType": "SOUP", "picture":"https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTgIlq4eVZCLkDm02JrniQ7chZpNMXPAF1CfA3ll1H2P3F02NG0TWoCViWDCKgHdDI8EJqK2bCo0hAxhmFQOF41op-CZDffv1gbtx_vR4w&s=10"},
            {"name": "Creme Brulee", "price": 5.00, "toppings": {}, "diet": [], "dishType": "DESERT", "dishSubType": "ICECREAM", "picture":"https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTgIlq4eVZCLkDm02JrniQ7chZpNMXPAF1CfA3ll1H2P3F02NG0TWoCViWDCKgHdDI8EJqK2bCo0hAxhmFQOF41op-CZDffv1gbtx_vR4w&s=10"},
            {"name": "Quiche Lorraine", "price": 8.50, "toppings": {}, "diet": [], "dishType": "MAINCOURSE", "dishSubType": "PIE", "picture":"https://assets.afcdn.com/recipe/20221010/135915_w1024h1024c1cx999cy749cxt0cyt0cxb1999cyb1499.jpg"},
        ]
    ]

    # CREATE DISHES
    for restaurant_id, dishes in enumerate(dishes_per_restaurant):
        for d in dishes:
            test_api(f"{base}/{restaurant_id}/dishes", "POST", d, 201)

    print("\n=== INSERTION DES HORAIRES ===\n")

    schedules = [
        # Restaurant 0 : horaires simples
        [
            {"startTime": "11:30:00", "endTime": "14:00:00", "dayOfWeek": "MONDAY", "capacity": 4},
            {"startTime": "18:00:00", "endTime": "22:00:00", "dayOfWeek": "MONDAY", "capacity": 4},
            {"startTime": "11:30:00", "endTime": "14:00:00", "dayOfWeek": "TUESDAY", "capacity": 5},
            {"startTime": "18:00:00", "endTime": "22:00:00", "dayOfWeek": "TUESDAY", "capacity": 5},
        ],
        # Restaurant 1 : italien, ferme lundi
        [
            {"startTime": "11:30:00", "endTime": "14:00:00", "dayOfWeek": "MONDAY", "capacity": 1},
            {"startTime": "12:00:00", "endTime": "14:30:00", "dayOfWeek": "TUESDAY", "capacity": 1},
            {"startTime": "19:00:00", "endTime": "23:00:00", "dayOfWeek": "TUESDAY", "capacity": 1},
            {"startTime": "12:00:00", "endTime": "14:30:00", "dayOfWeek": "WEDNESDAY", "capacity": 1},
            {"startTime": "19:00:00", "endTime": "23:00:00", "dayOfWeek": "WEDNESDAY", "capacity": 1},
        ],
        # Restaurant 2 : petit restaurant petites capacites
        [
            {"startTime": "11:45:00", "endTime": "14:15:00", "dayOfWeek": "THURSDAY", "capacity": 2},
            {"startTime": "18:30:00", "endTime": "22:00:00", "dayOfWeek": "THURSDAY", "capacity": 2},
            {"startTime": "11:45:00", "endTime": "14:15:00", "dayOfWeek": "FRIDAY", "capacity": 3},
            {"startTime": "18:30:00", "endTime": "22:00:00", "dayOfWeek": "FRIDAY", "capacity": 3},
        ],
        # Restaurant 3 : francais, ouvert week-end
        [
            {"startTime": "12:00:00", "endTime": "15:00:00", "dayOfWeek": "SATURDAY", "capacity": 7},
            {"startTime": "19:00:00", "endTime": "23:00:00", "dayOfWeek": "SATURDAY", "capacity": 7},
            {"startTime": "12:00:00", "endTime": "15:00:00", "dayOfWeek": "SUNDAY", "capacity": 6},
            {"startTime": "19:00:00", "endTime": "23:00:00", "dayOfWeek": "SUNDAY", "capacity": 5},
        ]
    ]

    # CREATE SCHEDULES
    for restaurant_id, scheds in enumerate(schedules):
        for s in scheds:
            payload = {"restaurantId": restaurant_id, **s}
            test_api(f"{base}/{restaurant_id}/schedules", "POST", payload, 201)


def inject_mock_customer_data():
    base = "http://localhost:8080/customers"

    customerName = "Testeur"

    test_api(f"{base}", "POST", {"customerName": "Testeur"}, 201)
    
    payload = {
            "customerName":"Testeur",
            "credits":20
            }

    test_api(f"{base}/credits","PUT",payload,201)


# ----------------------------------------------------------
# EXECUTION
# ----------------------------------------------------------

if __name__ == "__main__":
    print("\n" + "="*50)
    print("INSERTION DE DONNEES MOCK - localhost:8080")
    print("="*50)
    
    inject_mock_restaurant_data()

    inject_mock_customer_data()
    
    print("\n" + "="*50)
    print("FIN DE L'INSERTION")
    print("="*50)
