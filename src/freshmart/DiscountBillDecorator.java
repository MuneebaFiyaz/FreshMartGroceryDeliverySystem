package freshmart;

public class DiscountBillDecorator extends BillDecorator {

    private final double discount;

    public DiscountBillDecorator(BillComponent component, double discount) {
        super(component);
        this.discount = discount;
    }

    @Override
    public double getAmount() {
        return component.getAmount() - discount;
    }
}
