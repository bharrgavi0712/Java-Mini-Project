import java.util.LinkedList;
import java.util.Queue;

public class Canteen {

    private Queue<Order> orders = new LinkedList<>();
    private int nextToken = 100;

    public int generateToken() {
        return nextToken++;
    }

    public void addOrder(Order order) {
        orders.add(order);
    }

    public Order getCurrentOrder() {
        return orders.peek();
    }

    public Queue<Order> getOrders() {
        return orders;
    }

    public void removeCurrentOrder() {
        orders.poll();
    }
}
