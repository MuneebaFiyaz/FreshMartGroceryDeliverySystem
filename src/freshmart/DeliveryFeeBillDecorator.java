package freshmart;

public class DeliveryFeeBillDecorator extends BillDecorator {

    private final double deliveryFee;

    public DeliveryFeeBillDecorator(BillComponent component, double deliveryFee) {
        super(component);
        this.deliveryFee = deliveryFee;
    }

    @Override
    public double getAmount() {
        return component.getAmount() + deliveryFee;
    }
}
