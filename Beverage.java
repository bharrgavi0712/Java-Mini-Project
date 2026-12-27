public class Beverage extends FoodItem {

    public Beverage(int id, String name, double price) {
        super(id, name, price);
    }

    @Override
    public String getCategory() {
        return "Beverage";
    }
}
