package freshmart;

public interface OrderObserver {
    void update(Order order, OrderStatus status);
}
