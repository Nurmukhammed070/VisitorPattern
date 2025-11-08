public class Drink implements FoodItem {
    private String name;
    private String temperature;
    private double basePrice;
    private int calories;

    public Drink(String name, String temperature, double basePrice, int calories) {
        this.name = name;
        this.temperature = temperature;
        this.basePrice = basePrice;
        this.calories = calories;
    }

    public String getName() {
        return name;
    }

    public String getTemperature() {
        return temperature;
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