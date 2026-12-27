import java.util.ArrayList;
public class Order implements Billable {

    private int token;
    private String customerName;
    private ArrayList<FoodItem> items;
    private ArrayList<Integer> quantities;
    private String status;

    public Order(int token, String customerName) {
        this.token = token;
        this.customerName = customerName;
        items = new ArrayList<>();
        quantities = new ArrayList<>();
        status = "Pending";
    }

    public void addItem(FoodItem item, int quantity) {
        items.add(item);
        quantities.add(quantity);
    }

    @Override
    public double calculateBill() {
        double total = 0;

        for (int i = 0; i < items.size(); i++) {
            total += items.get(i).getPrice() * quantities.get(i);
        }

        return total;
    }

    public int getToken() {
        return token;
    }

    public String getCustomerName() {
        return customerName;
    }

    public ArrayList<FoodItem> getItems() {
        return items;
    }

    public ArrayList<Integer> getQuantities() {
        return quantities;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
