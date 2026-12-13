package freshmart;

public class CategoryPricingStrategy implements PricingStrategy {

    private final Category category;
    // This keeps category data in one enum and exposes it through a pricing strategy.

    public CategoryPricingStrategy(Category category) {
        if (category == null) {
            throw new IllegalArgumentException("Category cannot be empty.");
        }
        this.category = category;
    }

    @Override
    public double getDeliveryFee() {
        return category.getDeliveryFee();
    }

    @Override
    public double getDiscountRate() {
        return category.getDiscountRate();
    }

    @Override
    public double getTaxRate() {
        return category.getTaxRate();
    }
}
