package ua.edu.ucu.apps.orders.order;

/** An observer of our own: prints a log line on every status change, without touching Order. */
public class LoggingOrderObserver implements OrderObserver {
    @Override
    public void update(Order order, OrderStatus status) {
        System.out.println("[order " + order.getId() + "] " + status);
    }
}
