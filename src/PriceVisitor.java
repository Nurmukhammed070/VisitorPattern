public class PriceVisitor implements FoodVisitor {
    private double total = 0;

    @Override
    public void visit(Pizza pizza) {
        double finalPrice = pizza.getBasePrice() * 1.12; //+12%
        System.out.printf("Pizza (%s %s): %.0f ₸%n", pizza.getSize(), pizza.getName(), finalPrice);
        total += finalPrice;
    }

    @Override
    public void visit(Burger burger) {
        double finalPrice = burger.getBasePrice() * 1.12;
        System.out.printf("Burger (%s %s): %.0f ₸%n", burger.getType(), burger.getName(), finalPrice);
        total += finalPrice;
    }

    @Override
    public void visit(Drink drink) {
        double finalPrice = drink.getBasePrice() * 1.12;
        System.out.printf("Drink (%s, %s): %.0f ₸%n", drink.getName(), drink.getTemperature(), finalPrice);
        total += finalPrice;
    }

    public double getTotal() {
        return total;
    }
}