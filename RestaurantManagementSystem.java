import java.util.Scanner;

// Interface for Payment
interface Payment {
    void pay(double amount);
}

// Cash Payment Implementation
class CashPayment implements Payment {
    public void pay(double amount) {
        System.out.println("Payment of Rs. " + amount + " completed successfully (Cash).");
    }
}

// Parent Class
class Person {
    String name;
    String phone;

    Person(String name, String phone) {
        this.name = name;
        this.phone = phone;
    }
}

// Staff Class (Inheritance)
class Staff extends Person {
    int staffId;
    String role;

    Staff(int staffId, String name, String phone, String role) {
        super(name, phone);
        this.staffId = staffId;
        this.role = role;
    }
}

// Menu Item Class
class MenuItem {
    int itemId;
    String itemName;
    String category;
    double price;

    MenuItem(int itemId, String itemName, String category, double price) {
        this.itemId = itemId;
        this.itemName = itemName;
        this.category = category;
        this.price = price;
    }

    void displayItem() {
        System.out.println(itemId + ". " + itemName + " (" + category + ") - Rs. " + price);
    }
}

// Order Class
class Order {
    MenuItem item;
    int quantity;

    Order(MenuItem item, int quantity) {
        this.item = item;
        this.quantity = quantity;
    }

    double calculateTotal() {
        return item.price * quantity;
    }
}

// Main Class
public class RestaurantManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Staff login
        Staff staff = new Staff(101, "Rahul", "9876543210", "Cashier");
        System.out.println("Staff Logged In: " + staff.name + " (" + staff.role + ")");

        // Menu items
        MenuItem item1 = new MenuItem(1, "Burger", "Fast Food", 120);
        MenuItem item2 = new MenuItem(2, "Pizza", "Fast Food", 250);
        MenuItem item3 = new MenuItem(3, "Pasta", "Italian", 200);
        MenuItem item4 = new MenuItem(4, "Sandwich", "Snacks", 90);
        MenuItem item5 = new MenuItem(5, "Cold Coffee", "Beverage", 80);

        System.out.println("\n------ RESTAURANT MENU ------");
        item1.displayItem();
        item2.displayItem();
        item3.displayItem();
        item4.displayItem();
        item5.displayItem();

        // Taking order
        System.out.print("\nEnter Item ID to order: ");
        int choice = sc.nextInt();

        System.out.print("Enter Quantity: ");
        int quantity = sc.nextInt();

        MenuItem selectedItem = null;

        if (choice == 1) selectedItem = item1;
        else if (choice == 2) selectedItem = item2;
        else if (choice == 3) selectedItem = item3;
        else if (choice == 4) selectedItem = item4;
        else if (choice == 5) selectedItem = item5;
        else {
            System.out.println("Invalid item selection!");
            sc.close();
            return;
        }

        Order order = new Order(selectedItem, quantity);
        double totalAmount = order.calculateTotal();

        // Order summary
        System.out.println("\nOrdered Item: " + selectedItem.itemName);
        System.out.println("Category: " + selectedItem.category);
        System.out.println("Quantity: " + quantity);
        System.out.println("Total Amount: Rs. " + totalAmount);

        // Payment
        Payment payment = new CashPayment();
        payment.pay(totalAmount);

        System.out.println("\nOrder completed successfully!");
        System.out.println("Thank you for visiting our restaurant.");

        sc.close();
    }
}
