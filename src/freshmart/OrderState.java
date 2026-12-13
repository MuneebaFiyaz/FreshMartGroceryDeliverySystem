package freshmart;

import java.io.Serializable;

public interface OrderState extends Serializable {
    OrderStatus getStatus();
    void cancel(Order order);
    void transitionTo(Order order, OrderStatus newStatus);
}
