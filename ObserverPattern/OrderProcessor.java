package ObserverPattern;
import DataModels.Order;
import java.util.ArrayList;
import java.util.List;

public class OrderProcessor {
    private List<OrderObserver> observers = new ArrayList<>();

    public void addObserver(OrderObserver observer) {
        observers.add(observer);
    }

    public void removeObserver(OrderObserver observer) {
        observers.remove(observer);
    }

    public void processOrder(Order order) {
        System.out.println("Processing order: " + order.order()+"...");
        System.out.println("Order processed successfully");
        notifyObservers(order);
    }

    private void notifyObservers(Order order) {
        for (OrderObserver observer : observers) {
            observer.update(order);
        }
    }
}
