public class Pizza implements FoodItem {
    private String name;
    private String size;
    private double basePrice;
    private int calories;

    public Pizza(String name, String size, double basePrice, int calories) {
        this.name = name;
        this.size = size;
        this.basePrice = basePrice;
        this.calories = calories;
    }

    public String getName() {
        return name;
    }

    public String getSize() {
        return size;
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