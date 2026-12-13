package freshmart;

public class TaxBillDecorator extends BillDecorator {

    private final double tax;

    public TaxBillDecorator(BillComponent component, double tax) {
        super(component);
        this.tax = tax;
    }

    @Override
    public double getAmount() {
        return component.getAmount() + tax;
    }
}
