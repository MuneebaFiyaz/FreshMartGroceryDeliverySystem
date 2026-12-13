package freshmart;

import java.time.LocalDate;
import java.util.ArrayList;

public class DeliveryOrderBuilder {

    private String orderId;
    private Customer customer;
    private LocalDate deliveryDate;
    private String deliveryTimeSlot;
    private final ArrayList<OrderItem> orderItems = new ArrayList<>();

    public DeliveryOrderBuilder setOrderId(String orderId) {
        this.orderId = orderId;
        return this;
    }

    public DeliveryOrderBuilder setCustomer(Customer customer) {
        this.customer = customer;
        return this;
    }

    public DeliveryOrderBuilder setDeliveryDate(LocalDate deliveryDate) {
        this.deliveryDate = deliveryDate;
        return this;
    }

    public DeliveryOrderBuilder setDeliveryTimeSlot(String deliveryTimeSlot) {
        this.deliveryTimeSlot = deliveryTimeSlot;
        return this;
    }

    public DeliveryOrderBuilder addOrderItem(Product product, int quantity) {
        // Basically, repeated products are kept as one OrderItem instead of
        // creating several entries for the same product.
        if (product == null) {
            throw new IllegalArgumentException("Product cannot be empty.");
        }

        if (quantity <= 0 || quantity > product.getStockQuantity()) {
            throw new IllegalArgumentException("Invalid product quantity.");
        }

        for (OrderItem item : orderItems) {
            if (item.getProduct().getProductId().equalsIgnoreCase(
                    product.getProductId())) {
                int combinedQuantity = item.getQuantity() + quantity;
                if (combinedQuantity > product.getStockQuantity()) {
                    throw new IllegalArgumentException("Insufficient stock.");
                }
                item.setQuantity(combinedQuantity);
                return this;
            }
        }

        orderItems.add(new OrderItem(product, quantity));
        return this;
    }

    public Order build() {
        // This is the final guard before the order leaves the builder.
        if (orderId == null || orderId.isBlank()) {
            throw new IllegalArgumentException("Order ID cannot be empty.");
        }
        if (customer == null) {
            throw new IllegalArgumentException("Customer cannot be empty.");
        }
        if (deliveryDate == null || !deliveryDate.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException(
                    "Delivery date must be after today.");
        }
        if (deliveryTimeSlot == null || deliveryTimeSlot.isBlank()) {
            throw new IllegalArgumentException("Delivery time slot is required.");
        }
        if (orderItems.isEmpty()) {
            throw new IllegalArgumentException("Order must contain at least one product.");
        }

        Order order = new Order(orderId, customer, deliveryDate,
                deliveryTimeSlot);
        for (OrderItem item : orderItems) {
            order.addOrderItem(item.getProduct(), item.getQuantity());
        }
        return order;
    }
}
