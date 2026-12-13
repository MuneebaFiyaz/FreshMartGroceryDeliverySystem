package freshmart;

public interface PricingStrategy {
    double getDeliveryFee();
    double getDiscountRate();
    double getTaxRate();
}
