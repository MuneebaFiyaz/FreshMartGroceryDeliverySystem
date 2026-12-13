
package freshmart;

public class Customer extends User implements OrderObserver {
// Customer-specific properties and methods

    private String nic;
    private String deliveryAddress;

    public Customer(String nic, String fullName, String contactNumber,
                    String deliveryAddress, String emailAddress) {

        super(fullName, contactNumber, emailAddress);
        if (nic == null || nic.isBlank()) {
            throw new IllegalArgumentException("NIC cannot be empty.");
        }
        if (deliveryAddress == null || deliveryAddress.isBlank()) {
            throw new IllegalArgumentException("Delivery address cannot be empty.");
        }
        this.nic = nic;
        this.deliveryAddress = deliveryAddress;
    }

    public String getNic() {
        return nic;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public void setDeliveryAddress(String deliveryAddress) {
        if (deliveryAddress == null || deliveryAddress.isBlank()) {
            throw new IllegalArgumentException("Delivery address cannot be empty.");
        }
        this.deliveryAddress = deliveryAddress;
    }

    @Override
    public void displayDetails() {
        System.out.println("NIC: " + nic);
        System.out.println("Name: " + getFullName());
        System.out.println("Contact: " + getContactNumber());
        System.out.println("Email: " + getEmailAddress());
        System.out.println("Delivery Address: " + deliveryAddress);
    }

    @Override
    public void update(Order order, OrderStatus status) {
        // This is intentionally shown in the console for a simple observable
        // notification, while keeping the message independent of the order state.
        System.out.println("Notification for " + fullNameForNotification()
                + ": Order " + order.getOrderId()
                + " status changed to " + status + ".");
    }

    private String fullNameForNotification() {
        return getFullName();
    }
}
