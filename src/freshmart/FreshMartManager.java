
package freshmart;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Map;
import java.io.*;

public class FreshMartManager {

    private ArrayList<Product> products;
    private ArrayList<Customer> customers;
    private ArrayList<Order> orders;

    private static final String DATA_FILE = "freshmart-data.ser";

    public FreshMartManager() {

        products = new ArrayList<>();
        customers = new ArrayList<>();
        orders = new ArrayList<>();

        loadData();
    }

    private void saveData() {

        try (ObjectOutputStream output =
                new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {

            output.writeObject(products);
            output.writeObject(customers);
            output.writeObject(orders);

        } catch (IOException e) {
            System.out.println("Error saving data.");
        }
    }

    @SuppressWarnings("unchecked")
    private void loadData() {
        File dataFile = new File(DATA_FILE);
        if (!dataFile.exists()) {
            System.out.println("Starting with new data.");
            return;
        }

        try (ObjectInputStream input =
                new ObjectInputStream(new FileInputStream(dataFile))) {

            ArrayList<Product> loadedProducts =
                    (ArrayList<Product>) input.readObject();
            ArrayList<Customer> loadedCustomers =
                    (ArrayList<Customer>) input.readObject();
            ArrayList<Order> loadedOrders =
                    (ArrayList<Order>) input.readObject();

            products = loadedProducts;
            customers = loadedCustomers;
            orders = loadedOrders;
            System.out.println("Saved data loaded successfully.");

        } catch (IOException | ClassNotFoundException e) {
            throw new IllegalStateException(
                    "Unable to load saved data from " + dataFile.getAbsolutePath(),
                    e
            );
        }
    }

    public boolean addProduct(Product product) {

        if (product == null || searchProductById(product.getProductId()) != null) {
            return false;
        }

        products.add(product);
        saveData();

        return true;
    }

    public boolean updateProduct(String productId,
                                 String productName,
                                 double unitPrice) {

        Product product = searchProductById(productId);

        if (product == null || productName == null
                || productName.isBlank() || unitPrice <= 0) {
            return false;
        }

        product.setProductName(productName);
        product.setUnitPrice(unitPrice);

        saveData();

        return true;
    }

    public boolean removeProduct(String productId) {

        Product product = searchProductById(productId);

        if (product == null) {
            return false;
        }

        for (Order order : orders) {

            if (order.getOrderStatus() == OrderStatus.CANCELLED
                    || order.getOrderStatus() == OrderStatus.DELIVERED) {
                continue;
            }

            for (OrderItem item : order.getOrderItems()) {

                if (item.getProduct().getProductId().equalsIgnoreCase(productId)) {
                    return false;
                }
            }
        }

        products.remove(product);
        saveData();

        return true;
    }

    public boolean updateStock(String productId, int quantity) {

        Product product = searchProductById(productId);

        if (product == null || quantity < 0) {
            return false;
        }

        product.setStockQuantity(quantity);
        saveData();

        return true;
    }

    public Product searchProductById(String productId) {

        for (Product product : products) {

            if (product.getProductId().equalsIgnoreCase(productId)) {
                return product;
            }
        }

        return null;
    }

    public ArrayList<Product> searchProductsByName(String name) {

        ArrayList<Product> results = new ArrayList<>();

        if (name == null || name.isBlank()) {
            return results;
        }

        for (Product product : products) {

            if (product.getProductName().toLowerCase()
                    .contains(name.toLowerCase())) {
                results.add(product);
            }
        }

        return results;
    }

    public ArrayList<Product> browseProductsByCategory(Category category) {

        ArrayList<Product> results = new ArrayList<>();

        if (category == null) {
            return results;
        }

        for (Product product : products) {

            if (product.getCategory() == category) {
                results.add(product);
            }
        }

        return results;
    }

    public ArrayList<Product> getProducts() {
        return new ArrayList<>(products);
    }

    public boolean registerCustomer(Customer customer) {

        if (customer == null) {
            return false;
        }

        for (Customer existing : customers) {

            if (existing.getNic().equalsIgnoreCase(customer.getNic())) {
                return false;
            }
        }

        customers.add(customer);
        saveData();

        return true;
    }

    public Customer searchCustomerByNic(String nic) {

        if (nic == null || nic.isBlank()) {
            return null;
        }

        for (Customer customer : customers) {

            if (customer.getNic().equalsIgnoreCase(nic)) {
                return customer;
            }
        }

        return null;
    }

    public boolean updateCustomer(String nic, String fullName,
                                  String contactNumber,
                                  String address, String emailAddress) {

        Customer customer = searchCustomerByNic(nic);

        if (customer == null
                || fullName == null || fullName.isBlank()
                || contactNumber == null || contactNumber.isBlank()
                || address == null || address.isBlank()
                || emailAddress == null
                || !emailAddress.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {
            return false;
        }

        customer.setFullName(fullName);
        customer.setContactNumber(contactNumber);
        customer.setDeliveryAddress(address);
        customer.setEmailAddress(emailAddress);

        saveData();

        return true;
    }

    public void displayInventoryByCategory(Category category) {

        ArrayList<Product> results = browseProductsByCategory(category);

        if (results.isEmpty()) {
            System.out.println("No products found in this category.");
            return;
        }

        for (Product product : results) {
            product.displayProduct();
            System.out.println();
        }
    }

    public boolean placeOrder(Order order) {

        if (order == null || order.getOrderItems().isEmpty()
                || order.getOrderStatus() != OrderStatus.PLACED) {
            return false;
        }

        for (Order existing : orders) {

            if (existing.getOrderId().equalsIgnoreCase(order.getOrderId())) {
                return false;
            }
        }

        Map<Category, Double> categoryTotals =
                new EnumMap<>(Category.class);

        for (OrderItem item : order.getOrderItems()) {

            Product product = searchProductById(
                    item.getProduct().getProductId()
            );

            if (product == null
                    || product.getStockQuantity() <= 0
                    || item.getQuantity() > product.getStockQuantity()) {
                return false;
            }

            Category category = product.getCategory();

            categoryTotals.merge(
                    category,
                    item.calculateSubtotal(),
                    Double::sum
            );
        }

        for (Map.Entry<Category, Double> entry : categoryTotals.entrySet()) {

            if (entry.getValue() < entry.getKey().getMinimumOrderValue()) {
                return false;
            }
        }

        for (OrderItem item : order.getOrderItems()) {

            Product product = searchProductById(
                    item.getProduct().getProductId()
            );

            product.setStockQuantity(
                    product.getStockQuantity() - item.getQuantity()
            );
        }

        orders.add(order);
        saveData();

        return true;
    }

    public ArrayList<Order> getCustomerOrderHistory(String nic) {

        ArrayList<Order> history = new ArrayList<>();

        if (nic == null || nic.isBlank()) {
            return history;
        }

        for (Order order : orders) {

            if (order.getCustomer().getNic().equalsIgnoreCase(nic)) {
                history.add(order);
            }
        }

        return history;
    }

     public boolean cancelOrder(String orderId, String nic) {
        if (orderId == null || orderId.isBlank()
                || nic == null || nic.isBlank()) {
            return false;
        }

        String enteredOrderId = orderId.trim();
        String enteredNic = nic.trim();

        for (Order order : orders) {
            if (!order.getOrderId().trim()
                    .equalsIgnoreCase(enteredOrderId)) {
                continue;
            }

            if (!order.getCustomer().getNic().trim()
                    .equalsIgnoreCase(enteredNic)) {
                continue;
            }

            try {
                if (!order.cancelOrder()) {
                    return false;
                }

                for (OrderItem item : order.getOrderItems()) {
                    Product product = searchProductById(
                            item.getProduct().getProductId()
                    );

                    if (product != null) {
                        product.setStockQuantity(
                                product.getStockQuantity()
                                        + item.getQuantity()
                        );
                    }
                }

                saveData();
                return true;
            } catch (IllegalStateException e) {
                return false;
            }
        }

        return false;
    }
}