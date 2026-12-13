package freshmart;

public enum Category {

    VEGETABLES(300, 2000, 0.05, 0.05),
    FRUITS(350, 2500, 0.05, 0.05),
    DAIRY(400, 3000, 0.08, 0.08),
    HOUSEHOLD_ESSENTIALS(500, 4000, 0.10, 0.10);

    private final double deliveryFee;
    private final double minimumOrderValue;
    private final double discountRate;
    private final double taxRate;

    Category(double deliveryFee, double minimumOrderValue,
             double discountRate, double taxRate) {

        this.deliveryFee = deliveryFee;
        this.minimumOrderValue = minimumOrderValue;
        this.discountRate = discountRate;
        this.taxRate = taxRate;
    }

    public double getDeliveryFee() {
        return deliveryFee;
    }

    public double getMinimumOrderValue() {
        return minimumOrderValue;
    }

    public double getDiscountRate() {
        return discountRate;
    }

    public double getTaxRate() {
        return taxRate;
    }
}
