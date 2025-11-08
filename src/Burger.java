public class Burger implements FoodItem {
    private String name;
    private String type;
    private double basePrice;
    private int calories;

    public Burger(String name, String type, double basePrice, int calories) {
        this.name = name;
        this.type = type;
        this.basePrice = basePrice;
        this.calories = calories;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public int getCalories() {
        return calories;
    }

    @Override
    public void accept(FoodVisitor visitor) {
        visitor.visit(this);
    }
}