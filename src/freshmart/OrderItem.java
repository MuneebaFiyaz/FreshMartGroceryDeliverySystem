
package freshmart;

import java.io.Serializable;

public class OrderItem implements Serializable {

    private static final long serialVersionUID = 1L;

    private Product product;
    private int quantity;

    public OrderItem(Product product, int quantity) {
        if (product == null) {
            throw new IllegalArgumentException("Product cannot be empty.");
        }

        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero.");
        }

        this.product = product;
        this.quantity = quantity;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero.");
        }

        this.quantity = quantity;
    }

    public double calculateSubtotal() {
        // This is kept on the order item because quantity belongs to this order, not Product.
        return product.getUnitPrice() * quantity;
    }

    public void displayOrderItem() {
        System.out.println("Product ID: " + product.getProductId());
        System.out.println("Product Name: " + product.getProductName());
        System.out.println("Category: " + product.getCategory());
        System.out.println("Unit Price: LKR " + product.getUnitPrice());
        System.out.println("Quantity: " + quantity);
        System.out.println("Subtotal: LKR " + calculateSubtotal());
    }
}
