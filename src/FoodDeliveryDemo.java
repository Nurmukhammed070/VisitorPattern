public class FoodDeliveryDemo {
    public static void main(String[] args) {
        Pizza pizza = new Pizza("Margherita", "Large", 4200, 900);
        Burger burger = new Burger("Beef Burger", "with Cheese", 3100, 700);
        Drink drink = new Drink("Cola", "Cold", 980, 150);

        PriceVisitor priceVisitor = new PriceVisitor();

        System.out.println("Welcome to Kausar!");
        System.out.println("====================================");
        System.out.println("\nPrice:");

        pizza.accept(priceVisitor);
        burger.accept(priceVisitor);
        drink.accept(priceVisitor);

        System.out.printf("Total: %.0f ₸%n", priceVisitor.getTotal());


        System.out.println("\nThank you for ordering! Have a great meal");
    }
}