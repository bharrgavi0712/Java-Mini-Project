public class Food extends FoodItem {

    public Food(int id, String name, double price) {
        super(id, name, price);
    }

    @Override
    public String getCategory() {
        return "Food";
    }
}