package freshmart;

public abstract class BillDecorator implements BillComponent {
    protected final BillComponent component;

    protected BillDecorator(BillComponent component) {
        this.component = component;
    }
}
