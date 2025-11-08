public interface MenuVisitor {
    void visit(Pizza pizza);
    void visit(Burger burger);
    void visit(Drink drink);
}