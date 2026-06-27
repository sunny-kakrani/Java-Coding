package lld_design.design_05_decorator;

public class Client {

    public static void main(String[] args) {

        // 1. Order Basic Margherita Pizza
        Pizza margheritaPizza = new MargheritaPizza();
        System.out.println("Order 1 :"+margheritaPizza.getDescription()+ "Of Rs.."+ margheritaPizza.getCost());

        //Add Toppings to the Margherita Pizza i.e (Extra Cheese)
        Pizza margherita_cheese_pizza= new CheeseToppingDecorator(new MargheritaPizza());
        System.out.println("Order 2 :"+margherita_cheese_pizza.getDescription()+ "Of Rs.."+ margherita_cheese_pizza.getCost());

        // 2. Order Basic  FarmHouse Pizza
        Pizza farmHousePizza = new FarmHousePizza();
        System.out.println("Order 3 :"+farmHousePizza.getDescription()+ "Of Rs.."+ farmHousePizza.getCost());

        //Add Toppings to the FarmHouse Pizza i.e (Extra Cheese + Extra Mushroom)

        Pizza farmhouse_mushroom_cheese_pizza= new CheeseToppingDecorator(new MushroomToppingDecorator(new FarmHousePizza()));
        System.out.println("Order 4 :"+farmhouse_mushroom_cheese_pizza.getDescription()+ "Of Rs.."+ farmhouse_mushroom_cheese_pizza.getCost());








    }
}
