
package freshmart;

import java.io.Serializable;

public class Product implements Serializable {

    private static final long serialVersionUID = 1L;

    private String productId;
    private String productName;
    private Category category;
    private double unitPrice;
    private int stockQuantity;
    private StockStatus stockStatus;

    public Product(String productId, String productName,
                   Category category, double unitPrice,
                   int stockQuantity) {

        if (productId == null || productId.isBlank()) {
            throw new IllegalArgumentException("Product ID cannot be empty.");
        }
        if (category == null) {
            throw new IllegalArgumentException("Category cannot be empty.");
        }
        this.productId = productId;
        this.productName = productName;
        this.category = category;
        setUnitPrice(unitPrice);
        setStockQuantity(stockQuantity);
        updateStockStatus();
    }

    public String getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public Category getCategory() {
        return category;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    public StockStatus getStockStatus() {
        return stockStatus;
    }

    public void setProductName(String productName) {
        if (productName == null || productName.isBlank()) {
            throw new IllegalArgumentException("Product name cannot be empty.");
        }
        this.productName = productName;
    }

    public void setUnitPrice(double unitPrice) {
        if (unitPrice <= 0) {
            throw new IllegalArgumentException("Price must be greater than zero.");
        }
        this.unitPrice = unitPrice;
    }

    public void setStockQuantity(int stockQuantity) {
        if (stockQuantity < 0) {
            throw new IllegalArgumentException("Stock cannot be negative.");
        }
        this.stockQuantity = stockQuantity;
        updateStockStatus();
    }

    public void updateStockStatus() {
        // Basically, the stock label is derived from quantity so the two cannot disagree.
        if (stockQuantity == 0) {
            stockStatus = StockStatus.OUT_OF_STOCK;
        } else if (stockQuantity <= 10) {
            stockStatus = StockStatus.LOW_STOCK;
        } else {
            stockStatus = StockStatus.IN_STOCK;
        }
    }

    public void displayProduct() {
        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + productName);
        System.out.println("Category: " + category);
        System.out.println("Unit Price: LKR " + unitPrice);
        System.out.println("Stock Quantity: " + stockQuantity);
        System.out.println("Stock Status: " + stockStatus);
    }
}
