
package freshmart;

import java.util.EnumMap;
import java.util.Map;

public class Invoice {

    private Order order;
    private double productTotal;
    private double discount;
    private double deliveryFee;
    private double tax;
    private double finalPayable;

    public Invoice(Order order) {

        if (order == null || order.getOrderItems().isEmpty()) {
            throw new IllegalArgumentException(
                "Cannot generate an invoice for an empty order."
            );
        }

        this.order = order;
        calculateInvoice();
    }

    private void calculateInvoice() {

        Map<Category, Double> categoryTotals =
                new EnumMap<>(Category.class);
        Map<Category, PricingStrategy> pricingStrategies =
                new EnumMap<>(Category.class);

        productTotal = 0;
        discount = 0;
        tax = 0;
        deliveryFee = 0;

        // This is the first pass: collect product totals and category pricing rules.
        for (OrderItem item : order.getOrderItems()) {

            Category category = item.getProduct().getCategory();
            double subtotal = item.calculateSubtotal();

            productTotal += subtotal;

            categoryTotals.merge(category, subtotal, Double::sum);
            pricingStrategies.putIfAbsent(
                    category,
                    new CategoryPricingStrategy(category)
            );
        }

        // Basically, discounts are only calculated for category totals when
        // the complete product total is above the LKR 10,000 threshold.
        if (productTotal > 10000) {

            for (Map.Entry<Category, Double> entry
                    : categoryTotals.entrySet()) {

                Category category = entry.getKey();
                double categoryTotal = entry.getValue();
                PricingStrategy pricing = pricingStrategies.get(category);

                    discount += categoryTotal * pricing.getDiscountRate();
            }
        }

        // This second pass calculates category tax after discount and keeps
        // the highest delivery fee because an order can contain several categories.
        for (Map.Entry<Category, Double> entry
                : categoryTotals.entrySet()) {

            Category category = entry.getKey();
            double categoryTotal = entry.getValue();
            PricingStrategy pricing = pricingStrategies.get(category);

            double categoryDiscount = 0;

            if (productTotal > 10000) {
                categoryDiscount =
                        categoryTotal * pricing.getDiscountRate();
            }

            double discountedTotal = categoryTotal - categoryDiscount;

            tax += discountedTotal * pricing.getTaxRate();

            deliveryFee = Math.max(
                    deliveryFee,
                    pricingStrategies.get(category).getDeliveryFee()
            );
        }

        // So, the final payable amount is built in the same sequence as the
        // bill calculation rule: product total, discount, fee, then tax.
        BillComponent bill = new ProductTotalBill(productTotal);
        bill = new DiscountBillDecorator(bill, discount);
        bill = new DeliveryFeeBillDecorator(bill, deliveryFee);
        bill = new TaxBillDecorator(bill, tax);
        finalPayable = bill.getAmount();
    }

    public double getProductTotal() {
        return productTotal;
    }

    public double getDiscount() {
        return discount;
    }

    public double getDeliveryFee() {
        return deliveryFee;
    }

    public double getTax() {
        return tax;
    }

    public double getFinalPayable() {
        return finalPayable;
    }

    public void displayInvoice() {

        Customer customer = order.getCustomer();

        System.out.println("\n   = FRESHMART INVOICE    =");

        System.out.println("Order ID: " + order.getOrderId());
        System.out.println("Customer: " + customer.getFullName());
        System.out.println("NIC: " + customer.getNic());
        System.out.println("Contact: " + customer.getContactNumber());
        System.out.println("Email: " + customer.getEmailAddress());
        System.out.println("Address: " + customer.getDeliveryAddress());

        System.out.println("\n  PRODUCT DETAILS  ");

        for (OrderItem item : order.getOrderItems()) {

            Product product = item.getProduct();

            System.out.println("Product ID: " + product.getProductId());
            System.out.println("Product Name: " + product.getProductName());
            System.out.println("Category: " + product.getCategory());
            System.out.println("Unit Price: LKR " + product.getUnitPrice());
            System.out.println("Quantity: " + item.getQuantity());
            System.out.println("Subtotal: LKR " + item.calculateSubtotal());

            System.out.println("  -");
        }

        System.out.println("Product Total: LKR " + productTotal);
        System.out.println("Discount: LKR " + discount);
        System.out.println("Delivery Fee: LKR " + deliveryFee);
        System.out.println("Tax: LKR " + tax);

        System.out.println("  -");
        System.out.println("FINAL PAYABLE: LKR " + finalPayable);

        System.out.println("    =");
    }
}
