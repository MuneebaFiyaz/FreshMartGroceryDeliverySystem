
package freshmart;

import java.time.LocalDate;
import java.util.ArrayList;
import java.io.Serializable;
import java.util.List;

public class Order implements Serializable, OrderSubject {

    private static final long serialVersionUID = 1L;

    private String orderId;
    private Customer customer;
    private ArrayList<OrderItem> orderItems;
    private LocalDate deliveryDate;
    private String deliveryTimeSlot;
    private OrderStatus orderStatus;
    private OrderState state;
    private transient List<OrderObserver> observers = new ArrayList<>();

    public Order(String orderId, Customer customer,
                 LocalDate deliveryDate, String deliveryTimeSlot) {

        if (orderId == null || orderId.isBlank()) {
            throw new IllegalArgumentException("Order ID cannot be empty.");
        }

        if (customer == null) {
            throw new IllegalArgumentException("Customer cannot be empty.");
        }

        if (deliveryDate == null || !deliveryDate.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException(
                "Delivery date must be after today."
            );
        }

        if (deliveryTimeSlot == null || deliveryTimeSlot.isBlank()) {
            throw new IllegalArgumentException("Delivery time slot is required.");
        }

        this.orderId = orderId;
        this.customer = customer;
        this.deliveryDate = deliveryDate;
        this.deliveryTimeSlot = deliveryTimeSlot;
        this.orderItems = new ArrayList<>();
        this.orderStatus = OrderStatus.PLACED;
        this.state = new PlacedState();
        this.observers = new ArrayList<>();
        observers.add(customer);
    }

    public String getOrderId() {
        return orderId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public ArrayList<OrderItem> getOrderItems() {
        return new ArrayList<>(orderItems);
    }

    public LocalDate getDeliveryDate() {
        return deliveryDate;
    }

    public String getDeliveryTimeSlot() {
        return deliveryTimeSlot;
    }

    public OrderStatus getOrderStatus() {
        return state == null ? orderStatus : state.getStatus();
    }

    public void addOrderItem(Product product, int quantity) {

        if (orderStatus != OrderStatus.PLACED) {
            throw new IllegalStateException("Cannot modify this order.");
        }

        if (product == null || product.getStockQuantity() <= 0) {
            throw new IllegalArgumentException("Product is not in stock.");
        }

        if (quantity <= 0 || quantity > product.getStockQuantity()) {
            throw new IllegalArgumentException("Invalid product quantity.");
        }

        for (OrderItem item : orderItems) {
            if (item.getProduct().getProductId().equals(product.getProductId())) {
                int newQuantity = item.getQuantity() + quantity;

                if (newQuantity > product.getStockQuantity()) {
                    throw new IllegalArgumentException("Insufficient stock.");
                }

                item.setQuantity(newQuantity);
                return;
            }
        }

        orderItems.add(new OrderItem(product, quantity));
    }

    public double calculateProductTotal() {

        double total = 0;

        for (OrderItem item : orderItems) {
            total += item.calculateSubtotal();
        }

        return total;
    }

    public void setOrderStatus(OrderStatus orderStatus) {

        if (orderStatus == null) {
            throw new IllegalArgumentException("Order status cannot be empty.");
        }

        if (state == null) {
            state = stateForStatus(this.orderStatus);
        }
        state.transitionTo(this, orderStatus);
    }

    private OrderState stateForStatus(OrderStatus status) {
        // Basically, this small factory keeps state creation in one place.
        if (status == OrderStatus.PROCESSING) return new ProcessingState();
        if (status == OrderStatus.OUT_FOR_DELIVERY) return new OutForDeliveryState();
        if (status == OrderStatus.DELIVERED) return new DeliveredState();
        if (status == OrderStatus.CANCELLED) return new CancelledState();
        return new PlacedState();
    }

    public void setState(OrderState state) {
        if (state == null) {
            throw new IllegalArgumentException("Order state cannot be empty.");
        }
        this.state = state;
        this.orderStatus = state.getStatus();
        // So, every successful status change reaches the registered customer.
        notifyObservers();
    }

    public void setStateForStatus(OrderStatus status) {
        setState(stateForStatus(status));
    }

    public boolean cancelOrder() {
        if (state == null) {
            state = stateForStatus(orderStatus);
        }
        state.cancel(this);
        return getOrderStatus() == OrderStatus.CANCELLED;
    }

    public void displayOrder() {

        System.out.println("\n   = ORDER DETAILS    =");
        System.out.println("Order ID: " + orderId);
        System.out.println("Customer: " + customer.getFullName());
        System.out.println("Delivery Date: " + deliveryDate);
        System.out.println("Delivery Time: " + deliveryTimeSlot);
        System.out.println("Order Status: " + orderStatus);

        System.out.println("\nOrdered Products:");

        for (OrderItem item : orderItems) {
            item.displayOrderItem();
            System.out.println(" -----");
        }

        System.out.println("Product Total: LKR " + calculateProductTotal());
    }

    @Override
    public void addObserver(OrderObserver observer) {
        if (observer == null) {
            throw new IllegalArgumentException("Observer cannot be empty.");
        }
        if (observers == null) {
            observers = new ArrayList<>();
        }
        if (!observers.contains(observer)) {
            observers.add(observer);
        }
    }

    @Override
    public void removeObserver(OrderObserver observer) {
        if (observers != null) {
            observers.remove(observer);
        }
    }

    @Override
    public void notifyObservers() {
        if (observers == null) {
            observers = new ArrayList<>();
        }
        if (customer != null && !observers.contains(customer)) {
            observers.add(customer);
        }
        for (OrderObserver observer : observers) {
            observer.update(this, getOrderStatus());
        }
    }
}
