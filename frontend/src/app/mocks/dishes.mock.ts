import { Dish } from "../models/restaurants/dish/dish.model";

export const EMPTY_DISH: Dish = {
    id: -1,
    name: "Empty",
    price: -1,
    restaurantId: -1,
    toppings: [],
    dishType: "Empty",
    dishSubType: "Empty",
    picture: "Empty",
    diet: ""
}

export const DISHES: Dish[] = [
    {
        id: 0,
        restaurantId: 0,
        name: 'Burger du Villard',
        toppings: [{ name: 'mozza', price: 2 }, { name: 'basilic', price: 2 }],
        price: 14.99,
        dishType: 'Plat principal',
        dishSubType: 'Burger',
        picture: 'https://www.yabio.fr/wp-content/uploads/2025/06/ingredients-burger.jpg',
        diet: ""
    },
    {
        id: 1,
        restaurantId: 0,
        name: 'Pizza Villard',
        toppings: [{ name: 'mozza', price: 2 }, { name: 'basilic', price: 2 }],
        price: 12.50,
        dishType: 'Plat principal',
        dishSubType: 'Burger',
        picture: 'https://www.yabio.fr/wp-content/uploads/2025/06/ingredients-burger.jpg',
        diet: ""
    },
    {
        id: 2,
        restaurantId: 0,
        name: 'Burger du Villard',
        toppings: [{ name: 'mozza', price: 2 }, { name: 'basilic', price: 2 }],
        price: 14.99,
        dishType: 'Plat principal',
        dishSubType: 'Burger',
        picture: 'https://www.yabio.fr/wp-content/uploads/2025/06/ingredients-burger.jpg',
        diet: ""
    },
    {
        id: 3,
        restaurantId: 0,
        name: 'Pizza Villard',
        toppings: [{ name: 'mozza', price: 2 }, { name: 'basilic', price: 2 }],
        price: 12.50,
        dishType: 'Plat principal',
        dishSubType: 'Burger',
        picture: 'https://www.yabio.fr/wp-content/uploads/2025/06/ingredients-burger.jpg',
        diet: ""
    },
    {
        id: 4,
        restaurantId: 0,
        name: 'Burger du Villard',
        toppings: [{ name: 'mozza', price: 2 }, { name: 'basilic', price: 2 }],
        price: 14.99,
        dishType: 'Plat principal',
        dishSubType: 'Burger',
        picture: 'https://www.yabio.fr/wp-content/uploads/2025/06/ingredients-burger.jpg',
        diet: ""
    },
    {
        id: 5,
        restaurantId: 0,
        name: 'Pizza Villard',
        toppings: [{ name: 'mozza', price: 2 }, { name: 'basilic', price: 2 }],
        price: 12.50,
        dishType: 'Plat principal - Burger',
        dishSubType: 'Burger',
        picture: 'https://www.yabio.fr/wp-content/uploads/2025/06/ingredients-burger.jpg',
        diet: ""
    }
]