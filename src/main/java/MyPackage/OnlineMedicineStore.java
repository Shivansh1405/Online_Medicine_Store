package MyPackage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.*;

// Medicine Class
class Medicine {
    private String name;
    private double price;
    private String description;
    private String expiryDate;
    private int stock;

    public Medicine(String name, double price, String description, String expiryDate, int stock) {
        this.name = name;
        this.price = price;
        this.description = description;
        this.expiryDate = expiryDate;
        this.stock = stock;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public String getDescription() {
        return description;
    }

    public String getExpiryDate() {
        return expiryDate;
    }

    public int getStock() {
        return stock;
    }

    @Override
    public String toString() {
        return "Medicine{name='" + name + "', price=$" + price + ", description='" + description + "', expiryDate='" + expiryDate + "', stock=" + stock + "}";
    }
}

// Medicine Store Class
class MedicineStore {
    public void displayMedicines() {
        try (Connection connection = Database.getConnection();
             Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM medicines")) {

            System.out.println("\nAvailable Medicines:");
            while (rs.next()) {
                System.out.println("Name: " + rs.getString("name") +
                                   ", Price: $" + rs.getDouble("price") +
                                   ", Description: " + rs.getString("description") +
                                   ", Expiry Date: " + rs.getString("expirydate") +
                                   ", Stock: " + rs.getInt("stock"));
            }
        } catch (SQLException e) {
            System.out.println("Error displaying medicines: " + e.getMessage());
        }
    }

    public Medicine getMedicine(String name) {
        try (Connection connection = Database.getConnection();
             PreparedStatement stmt = connection.prepareStatement("SELECT * FROM medicines WHERE name = ?")) {

            stmt.setString(1, name);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Medicine(rs.getString("name"), rs.getDouble("price"), rs.getString("description"), rs.getString("expirydate"), rs.getInt("stock"));
            }
        } catch (SQLException e) {
            System.out.println("Error finding medicine: " + e.getMessage());
        }
        return null;
    }

    public void addMedicine(String name, double price, String description, String expiryDate, int stock) {
        try (Connection connection = Database.getConnection();
             PreparedStatement stmt = connection.prepareStatement("INSERT INTO medicines (name, price, description, expirydate, stock) VALUES (?, ?, ?, ?, ?)")) {

            stmt.setString(1, name);
            stmt.setDouble(2, price);
            stmt.setString(3, description);
            stmt.setString(4, expiryDate);
            stmt.setInt(5, stock);
            stmt.executeUpdate();
            System.out.println("Medicine added successfully.");
        } catch (SQLException e) {
            System.out.println("Error adding medicine: " + e.getMessage());
        }
    }

    public void updateStock(String name, int quantity) {
        try (Connection connection = Database.getConnection();
             PreparedStatement stmt = connection.prepareStatement("UPDATE medicines SET stock = stock - ? WHERE name = ?")) {

            stmt.setInt(1, quantity);
            stmt.setString(2, name);
            int updated = stmt.executeUpdate();
            if (updated > 0) {
                System.out.println("Stock updated successfully.");
            } else {
                System.out.println("Medicine not found.");
            }
        } catch (SQLException e) {
            System.out.println("Error updating stock: " + e.getMessage());
        }
    }
}

// Shopping Cart Class
class ShoppingCart {
    public void addItem(Medicine medicine, int quantity) {
        try (Connection connection = Database.getConnection();
             PreparedStatement stmt = connection.prepareStatement("INSERT INTO cart (medicine_name, quantity) VALUES (?, ?)")) {

            stmt.setString(1, medicine.getName());
            stmt.setInt(2, quantity);
            stmt.executeUpdate();
            System.out.println("Added " + quantity + " of " + medicine.getName() + " to your cart.");
        } catch (SQLException e) {
            System.out.println("Error adding to cart: " + e.getMessage());
        }
    }

    public void displayCart() {
        try (Connection connection = Database.getConnection();
             Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM cart")) {

            System.out.println("\nYour Cart:");
            double total = 0;
            while (rs.next()) {
                String name = rs.getString("medicine_name");
                int quantity = rs.getInt("quantity");

                // Fetch price from the medicines table
                double price = getMedicinePrice(name);
                double itemTotal = price * quantity;
                total += itemTotal;

                System.out.println("Medicine: " + name + ", Quantity: " + quantity + ", Total Price: $" + itemTotal);
            }
            System.out.println("Total Amount: $" + total);
            checkout(total);
        } catch (SQLException e) {
            System.out.println("Error displaying cart: " + e.getMessage());
        }
    }

    private double getMedicinePrice(String name) {
        try (Connection connection = Database.getConnection();
             PreparedStatement stmt = connection.prepareStatement("SELECT price FROM medicines WHERE name = ?")) {

            stmt.setString(1, name);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getDouble("price");
            }
        } catch (SQLException e) {
            System.out.println("Error retrieving price: " + e.getMessage());
        }
        return 0;
    }

    private void checkout(double totalAmount) {
        @SuppressWarnings("resource")
		Scanner scanner = new Scanner(System.in);
        System.out.println("Choose payment method: ");
        System.out.println("1. Credit Card");
        System.out.println("2. Cash on Delivery");
        int paymentOption = scanner.nextInt();

        if (paymentOption == 1) {
            System.out.println("Please enter your card details.");
        }
        System.out.println("Your order has been placed! Total amount: $" + totalAmount);
    }

	


// Main Class
public class OnlineMedicineStore {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        MedicineStore store = new MedicineStore();
        ShoppingCart cart = new ShoppingCart();

        System.out.println("Welcome to the Online Medicine Store!");
        System.out.println("Are you a (1) Customer or (2) Supplier?");
        int role = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        if (role == 1) { // Customer
            while (true) {
                System.out.println("\n1. View Medicines");
                System.out.println("2. Add to Cart");
                System.out.println("3. View Cart");
                System.out.println("4. Exit");
                int option = scanner.nextInt();
                scanner.nextLine();

                if (option == 1) store.displayMedicines();
                else if (option == 2) {
                    System.out.print("Enter medicine name: ");
                    String name = scanner.nextLine();
                    Medicine medicine = store.getMedicine(name);
                    if (medicine != null) {
                        System.out.print("Enter quantity: ");
                        int quantity = scanner.nextInt();
                        cart.addItem(medicine, quantity);
                    }
                } else if (option == 3) cart.displayCart();
                else break;
            }
        } else { // Supplier - Password Authentication
            System.out.print("Enter Supplier Username: ");
            String username = scanner.nextLine();
            System.out.print("Enter Supplier Password: ");
            String password = scanner.nextLine();

            // For simplicity, we'll assume the supplier's credentials are hardcoded
            if ("supplier".equals(username) && "password123".equals(password)) {
                System.out.println("Login successful.");
                System.out.print("Enter new medicine name: ");
                String name = scanner.nextLine();
                System.out.print("Enter price: ");
                double price = scanner.nextDouble();
                System.out.print("Enter description: ");
                scanner.nextLine();
                String description = scanner.nextLine();
                System.out.print("Enter expiry date (yyyy-mm-dd): ");
                String expiryDate = scanner.nextLine();
                System.out.print("Enter stock: ");
                int stock = scanner.nextInt();

                store.addMedicine(name, price, description, expiryDate, stock);
            } else {
                System.out.println("Invalid credentials.");
            }
        }
        scanner.close();
    }
}
}
