package freshmart;

public class ProductTotalBill implements BillComponent {

    private final double amount;

    public ProductTotalBill(double amount) {
        this.amount = amount;
    }

    @Override
    public double getAmount() {
        return amount;
    }
}
