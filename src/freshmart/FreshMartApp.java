
package freshmart;

import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class FreshMartApp {

    private static Scanner scanner = new Scanner(System.in);
    private static FreshMartManager manager = new FreshMartManager();

    public static void main(String[] args) {
        addSampleProducts();
        showMainMenu();
    }

    private static void addSampleProducts() {
        manager.addProduct(new Product("P001", "Carrot",
                Category.VEGETABLES, 450, 50));

        manager.addProduct(new Product("P002", "Apple",
                Category.FRUITS, 800, 40));

        manager.addProduct(new Product("P003", "Fresh Milk",
                Category.DAIRY, 500, 30));

        manager.addProduct(new Product("P004", "Laundry Detergent",
                Category.HOUSEHOLD_ESSENTIALS, 1200, 25));
    }

    private static void showMainMenu() {
        int choice;

        do {
            System.out.println("\n");
            System.out.println("       FRESHMART SYSTEM");
            System.out.println();
            System.out.println("1. Administrator");
            System.out.println("2. Customer");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            choice = readInteger();

            switch (choice) {
                case 1:
                    showAdminMenu();
                    break;
                case 2:
                    showCustomerMenu();
                    break;
                case 3:
                    System.out.println("Thank you for using FreshMart!");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 3);
    }

    private static void showAdminMenu() {
        int choice;

        do {
            System.out.println("\n   = ADMINISTRATOR    =");
            System.out.println("1. Add Product");
            System.out.println("2. Update Product");
            System.out.println("3. Remove Product");
            System.out.println("4. Update Stock");
            System.out.println("5. View Inventory by Category");
            System.out.println("6. Back to Main Menu");
            System.out.print("Enter your choice: ");

            choice = readInteger();

            switch (choice) {
                case 1:
                    addProduct();
                    break;
                case 2:
                    updateProduct();
                    break;
                case 3:
                    removeProduct();
                    break;
                case 4:
                    updateStock();
                    break;
                case 5:
                    viewInventoryByCategory();
                    break;
                case 6:
                    System.out.println("Returning to main menu...");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 6);
    }

    private static void addProduct() {
        System.out.println("\n   = ADD PRODUCT    =");

        System.out.print("Enter Product ID: ");
        String productId = scanner.nextLine();

        System.out.print("Enter Product Name: ");
        String productName = scanner.nextLine();

        Category category = selectCategory();

        if (category == null) {
            return;
        }

        System.out.print("Enter Unit Price: ");
        double unitPrice = readDouble();

        System.out.print("Enter Stock Quantity: ");
        int stockQuantity = readInteger();

        try {
            Product product = new Product(
                    productId, productName, category,
                    unitPrice, stockQuantity);

            if (manager.addProduct(product)) {
                System.out.println("Product added successfully!");
            } else {
                System.out.println("Product ID already exists.");
            }

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void updateProduct() {
        System.out.println("\n   = UPDATE PRODUCT    =");

        System.out.print("Enter Product ID: ");
        String productId = scanner.nextLine();

        Product product = manager.searchProductById(productId);

        if (product == null) {
            System.out.println("Product not found.");
            return;
        }

        product.displayProduct();

        System.out.print("Enter new Product Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter new Unit Price: ");
        double price = readDouble();

        try {
            if (manager.updateProduct(productId, name, price)) {
                System.out.println("Product updated successfully!");
            } else {
                System.out.println("Unable to update product.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void removeProduct() {
        System.out.println("\n   = REMOVE PRODUCT    =");

        System.out.print("Enter Product ID: ");
        String productId = scanner.nextLine();

        if (manager.removeProduct(productId)) {
            System.out.println("Product removed successfully!");
        } else {
            System.out.println("Product could not be removed. Check the ID or active orders.");
        }
    }

    private static void updateStock() {
        System.out.println("\n   = UPDATE STOCK    =");

        System.out.print("Enter Product ID: ");
        String productId = scanner.nextLine();

        System.out.print("Enter new Stock Quantity: ");
        int quantity = readInteger();

        if (manager.updateStock(productId, quantity)) {
            System.out.println("Stock updated successfully!");
        } else {
            System.out.println("Unable to update stock. Check the product ID and quantity.");
        }
    }

    private static void viewInventoryByCategory() {
        System.out.println("\n   = VIEW INVENTORY    =");

        Category category = selectCategory();

        if (category != null) {
            manager.displayInventoryByCategory(category);
        }
    }

    private static void showCustomerMenu() {
        int choice;

        do {
            System.out.println("\n    = CUSTOMER     =");
            System.out.println("1. Register");
            System.out.println("2. Browse Products");
            System.out.println("3. Search Products");
            System.out.println("4. Place Order");
            System.out.println("5. View Order History");
            System.out.println("6. Cancel Order");
            System.out.println("7. Update Customer Account");
            System.out.println("8. Back to Main Menu");
            System.out.print("Enter your choice: ");

            choice = readInteger();

            switch (choice) {
                case 1:
                    registerCustomer();
                    break;
                case 2:
                    browseProducts();
                    break;
                case 3:
                    searchProducts();
                    break;
                case 4:
                    placeOrder();
                    break;
                case 5:
                    viewOrderHistory();
                    break;
                case 6:
                    cancelCustomerOrder();
                    break;
                case 7:
                    updateCustomerAccount();
                    break;
                case 8:
                    System.out.println("Returning to main menu...");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 8);
    }

    private static void registerCustomer() {
        System.out.println("\n   = CUSTOMER REGISTRATION    =");

        System.out.print("Enter NIC: ");
        String nic = scanner.nextLine();

        System.out.print("Enter Full Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Contact Number: ");
        String contact = scanner.nextLine();

        System.out.print("Enter Delivery Address: ");
        String address = scanner.nextLine();

        System.out.print("Enter Email Address: ");
        String email = scanner.nextLine();

        try {
            Customer customer = new Customer(
                    nic, name, contact, address, email);

            if (manager.registerCustomer(customer)) {
                System.out.println("Customer registered successfully!");
            } else {
                System.out.println("A customer with this NIC already exists.");
            }

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void updateCustomerAccount() {
        System.out.println("\n   = UPDATE CUSTOMER ACCOUNT    =");

        System.out.print("Enter NIC: ");
        String nic = scanner.nextLine();

        Customer customer = manager.searchCustomerByNic(nic);

        if (customer == null) {
            System.out.println("Customer not found.");
            return;
        }

        customer.displayDetails();

        System.out.print("Enter new Full Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter new Contact Number: ");
        String contact = scanner.nextLine();

        System.out.print("Enter new Delivery Address: ");
        String address = scanner.nextLine();

        System.out.print("Enter new Email Address: ");
        String email = scanner.nextLine();

        if (manager.updateCustomer(nic, name, contact, address, email)) {
            System.out.println("Customer account updated successfully!");
        } else {
            System.out.println("Unable to update customer account.");
            System.out.println("Name, contact, address, and email must be valid.");
        }
    }

    private static void browseProducts() {
        System.out.println("\n   = BROWSE PRODUCTS    =");

        Category category = selectCategory();

        if (category != null) {
            manager.displayInventoryByCategory(category);
        }
    }

    private static void searchProducts() {
        System.out.println("\n   = SEARCH PRODUCTS    =");
        System.out.println("1. Search by Product ID");
        System.out.println("2. Search by Product Name");
        System.out.print("Enter your choice: ");

        int choice = readInteger();

        if (choice == 1) {
            System.out.print("Enter Product ID: ");
            String id = scanner.nextLine();

            Product product = manager.searchProductById(id);

            if (product != null) {
                product.displayProduct();
            } else {
                System.out.println("Product not found.");
            }

        } else if (choice == 2) {
            System.out.print("Enter Product Name: ");
            String name = scanner.nextLine();

            var results = manager.searchProductsByName(name);

            if (results.isEmpty()) {
                System.out.println("No matching products found.");
            } else {
                for (Product product : results) {
                    product.displayProduct();
                    System.out.println();
                }
            }

        } else {
            System.out.println("Invalid choice.");
        }
    }

    private static void placeOrder() {
        System.out.println("\n   = PLACE ORDER    =");

        System.out.print("Enter Customer NIC: ");
        String nic = scanner.nextLine();

        Customer customer = manager.searchCustomerByNic(nic);

        if (customer == null) {
            System.out.println("Customer not found. Please register first.");
            return;
        }

        System.out.print("Enter Order ID: ");
        String orderId = scanner.nextLine();

        LocalDate deliveryDate;

        try {
            System.out.print("Enter Delivery Date (YYYY-MM-DD): ");
            deliveryDate = LocalDate.parse(scanner.nextLine());
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date format.");
            return;
        }

        System.out.print("Enter Delivery Time Slot: ");
        String timeSlot = scanner.nextLine();

        DeliveryOrderBuilder orderBuilder = new DeliveryOrderBuilder()
                .setOrderId(orderId)
                .setCustomer(customer)
                .setDeliveryDate(deliveryDate)
                .setDeliveryTimeSlot(timeSlot);

        String addAnother;

        do {
            System.out.print("Enter Product ID: ");
            String productId = scanner.nextLine();

            Product product = manager.searchProductById(productId);

            if (product == null) {
                System.out.println("Product not found.");
            } else {
                System.out.print("Enter Quantity: ");
                int quantity = readInteger();

                try {
                    orderBuilder.addOrderItem(product, quantity);
                    System.out.println("Product added to order.");
                } catch (IllegalArgumentException | IllegalStateException e) {
                    System.out.println("Error: " + e.getMessage());
                }
            }

            System.out.print("Add another product? (yes/no): ");
            addAnother = scanner.nextLine();

        } while (addAnother.equalsIgnoreCase("yes"));

        Order order;

        try {
            order = orderBuilder.build();
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
            return;
        }

        if (manager.placeOrder(order)) {
            System.out.println("\nOrder placed successfully!");

            Invoice invoice = new Invoice(order);
            invoice.displayInvoice();

        } else {
            System.out.println("Order could not be placed.");
            System.out.println("Check stock availability and category minimum order values.");
        }
    }

    private static void viewOrderHistory() {
        System.out.println("\n   = CUSTOMER ORDER HISTORY    =");

        System.out.print("Enter Customer NIC: ");
        String nic = scanner.nextLine();

        Customer customer = manager.searchCustomerByNic(nic);

        if (customer == null) {
            System.out.println("Customer not found. Please register first.");
            return;
        }

        var history = manager.getCustomerOrderHistory(nic);

        if (history.isEmpty()) {
            System.out.println("No orders found for this customer.");
            return;
        }

        System.out.println("\nOrder history for: " + customer.getFullName());

        for (Order order : history) {
            System.out.println("  --");
            System.out.println("Order ID: " + order.getOrderId());
            System.out.println("Delivery Date: " + order.getDeliveryDate());
            System.out.println("Delivery Time Slot: " + order.getDeliveryTimeSlot());
            System.out.println("Order Status: " + order.getOrderStatus());
            System.out.println("Products:");

            for (OrderItem item : order.getOrderItems()) {
                System.out.println("- " + item.getProduct().getProductName()
                        + " x " + item.getQuantity());
            }
        }

        System.out.println("  --");
    }

    private static void cancelCustomerOrder() {
        System.out.println("\n   = CANCEL ORDER    =");

        System.out.print("Enter Customer NIC: ");
        String nic = scanner.nextLine();

        Customer customer = manager.searchCustomerByNic(nic);

        if (customer == null) {
            System.out.println("Customer not found. Please register first.");
            return;
        }

        System.out.print("Enter Order ID: ");
        String orderId = scanner.nextLine();

        if (manager.cancelOrder(orderId, nic)) {
            System.out.println("Order cancelled successfully!");
            System.out.println("Product stock has been restored.");
        } else {
            System.out.println("Order not found or cannot be cancelled.");
        }
    }

    private static Category selectCategory() {
        System.out.println("\nSelect Category:");
        System.out.println("1. Vegetables");
        System.out.println("2. Fruits");
        System.out.println("3. Dairy");
        System.out.println("4. Household Essentials");
        System.out.print("Enter your choice: ");

        int choice = readInteger();

        switch (choice) {
            case 1:
                return Category.VEGETABLES;
            case 2:
                return Category.FRUITS;
            case 3:
                return Category.DAIRY;
            case 4:
                return Category.HOUSEHOLD_ESSENTIALS;
            default:
                System.out.println("Invalid category.");
                return null;
        }
    }

    private static int readInteger() {
        while (!scanner.hasNextInt()) {
            System.out.print("Please enter a valid number: ");
            scanner.nextLine();
        }

        int number = scanner.nextInt();
        scanner.nextLine();

        return number;
    }

    private static double readDouble() {
        while (!scanner.hasNextDouble()) {
            System.out.print("Please enter a valid amount: ");
            scanner.nextLine();
        }

        double number = scanner.nextDouble();
        scanner.nextLine();

        return number;
    }
}
