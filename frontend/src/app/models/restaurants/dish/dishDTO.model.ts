export interface DishDTO {
  name: string;
  price: number;
  toppings: { [key: string]: number };
  diet: string[];
  dishType: string;
  dishSubType: string;
  picture: string;
}
