
package freshmart;

class PlacedState implements OrderState {

    private static final long serialVersionUID = -4827433792947336035L;

    @Override
    public OrderStatus getStatus() {
        return OrderStatus.PLACED;
    }

    @Override
    public void cancel(Order order) {
        order.setState(new CancelledState());
    }

    @Override
    public void transitionTo(Order order, OrderStatus status) {
        if (status == OrderStatus.PROCESSING
                || status == OrderStatus.CANCELLED) {
            order.setStateForStatus(status);
        } else {
            throw new IllegalStateException("Invalid transition from Placed.");
        }
    }
}

class ProcessingState implements OrderState {

    private static final long serialVersionUID = 1L;

    @Override
    public OrderStatus getStatus() {
        return OrderStatus.PROCESSING;
    }

    @Override
    public void cancel(Order order) {
        order.setState(new CancelledState());
    }

    @Override
    public void transitionTo(Order order, OrderStatus status) {
        if (status == OrderStatus.OUT_FOR_DELIVERY
                || status == OrderStatus.CANCELLED) {
            order.setStateForStatus(status);
        } else {
            throw new IllegalStateException("Invalid transition from Processing.");
        }
    }
}

class OutForDeliveryState implements OrderState {

    private static final long serialVersionUID = 1L;

    @Override
    public OrderStatus getStatus() {
        return OrderStatus.OUT_FOR_DELIVERY;
    }

    @Override
    public void cancel(Order order) {
        throw new IllegalStateException(
                "Order cannot be cancelled after Out for Delivery.");
    }

    @Override
    public void transitionTo(Order order, OrderStatus status) {
        if (status == OrderStatus.DELIVERED) {
            order.setStateForStatus(status);
        } else {
            throw new IllegalStateException(
                    "Invalid transition from Out for Delivery.");
        }
    }
}

class DeliveredState implements OrderState {

    private static final long serialVersionUID = 1L;

    @Override
    public OrderStatus getStatus() {
        return OrderStatus.DELIVERED;
    }

    @Override
    public void cancel(Order order) {
        throw new IllegalStateException(
                "Delivered order cannot be cancelled.");
    }

    @Override
    public void transitionTo(Order order, OrderStatus status) {
        throw new IllegalStateException(
                "Delivered order cannot change status.");
    }
}

class CancelledState implements OrderState {

    private static final long serialVersionUID = 1L;

    @Override
    public OrderStatus getStatus() {
        return OrderStatus.CANCELLED;
    }

    @Override
    public void cancel(Order order) {
        throw new IllegalStateException(
                "Order is already cancelled.");
    }

    @Override
    public void transitionTo(Order order, OrderStatus status) {
        throw new IllegalStateException(
                "Cancelled order cannot change status.");
    }
}
