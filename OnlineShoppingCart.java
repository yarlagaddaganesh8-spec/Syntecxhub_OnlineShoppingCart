import java.util.*;

class Product {

    private int id;
    private String name;
    private double price;

    public Product(int id, String name, double price) {

        this.id = id;
        this.name = name;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }
}

public class OnlineShoppingCart {

    static Scanner sc = new Scanner(System.in);

    static ArrayList<Product> products = new ArrayList<>();

    static HashMap<Integer, Integer> cart = new HashMap<>();

    // Product Catalog
    public static void initializeProducts() {

        products.add(new Product(201, "Notebook", 50));
        products.add(new Product(202, "Pen", 10));
        products.add(new Product(203, "Pencil", 5));
        products.add(new Product(204, "Eraser", 3));
        products.add(new Product(205, "Scale", 15));
        products.add(new Product(206, "Marker", 25));
        products.add(new Product(207, "File Folder", 40));
        products.add(new Product(208, "Calculator", 350));
        products.add(new Product(209, "Sketch Pen Set", 120));
        products.add(new Product(210, "Drawing Book", 80));
    }

    // Display Products
    public static void viewProducts() {

        System.out.println("\n========== PRODUCT CATALOG ==========");

        System.out.printf("%-10s %-20s %-10s\n",
                "ID", "Product", "Price");

        for (Product p : products) {

            System.out.printf("%-10d %-20s ₹%.2f\n",
                    p.getId(),
                    p.getName(),
                    p.getPrice());
        }
    }

    // Find Product
    public static Product findProduct(int id) {

        for (Product p : products) {

            if (p.getId() == id) {
                return p;
            }
        }

        return null;
    }

    // Add Item To Cart
    public static void addToCart() {

        viewProducts();

        System.out.print("\nEnter Product ID: ");
        int id = sc.nextInt();

        Product product = findProduct(id);

        if (product == null) {

            System.out.println("Invalid Product ID!");
            return;
        }

        System.out.print("Enter Quantity: ");
        int quantity = sc.nextInt();

        if (quantity <= 0) {

            System.out.println("Quantity must be greater than 0.");
            return;
        }

        cart.put(id, cart.getOrDefault(id, 0) + quantity);

        System.out.println("Item Added Successfully!");
    }

    // View Cart
    public static void viewCart() {

        if (cart.isEmpty()) {

            System.out.println("Cart is Empty!");
            return;
        }

        double total = 0;

        System.out.println("\n============== YOUR CART ==============");

        System.out.printf("%-20s %-10s %-10s %-10s\n",
                "Product", "Price", "Qty", "Total");

        for (Map.Entry<Integer, Integer> entry : cart.entrySet()) {

            Product p = findProduct(entry.getKey());

            int qty = entry.getValue();

            double itemTotal = p.getPrice() * qty;

            total += itemTotal;

            System.out.printf("%-20s %-10.2f %-10d %-10.2f\n",
                    p.getName(),
                    p.getPrice(),
                    qty,
                    itemTotal);
        }

        System.out.println("---------------------------------------");
        System.out.println("Grand Total : ₹" + total);
    }

    // Update Quantity
    public static void updateQuantity() {

        if (cart.isEmpty()) {

            System.out.println("Cart is Empty!");
            return;
        }

        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();

        if (!cart.containsKey(id)) {

            System.out.println("Product Not Found In Cart!");
            return;
        }

        System.out.print("Enter New Quantity: ");
        int qty = sc.nextInt();

        if (qty <= 0) {

            System.out.println("Quantity Must Be Greater Than Zero!");
            return;
        }

        cart.put(id, qty);

        System.out.println("Quantity Updated Successfully!");
    }

    // Remove Item
    public static void removeItem() {

        if (cart.isEmpty()) {

            System.out.println("Cart is Empty!");
            return;
        }

        System.out.print("Enter Product ID To Remove: ");
        int id = sc.nextInt();

        if (cart.containsKey(id)) {

            cart.remove(id);

            System.out.println("Item Removed Successfully!");
        } else {

            System.out.println("Product Not Found In Cart!");
        }
    }

    // Search Product
    public static void searchProduct() {

        sc.nextLine();

        System.out.print("Enter Product Name: ");
        String search = sc.nextLine();

        boolean found = false;

        for (Product p : products) {

            if (p.getName().toLowerCase().contains(search.toLowerCase())) {

                System.out.println("\nProduct Found");
                System.out.println("ID    : " + p.getId());
                System.out.println("Name  : " + p.getName());
                System.out.println("Price : ₹" + p.getPrice());

                found = true;
            }
        }

        if (!found) {
            System.out.println("No Product Found!");
        }
    }

    // Checkout
    public static void checkout() {

        if (cart.isEmpty()) {

            System.out.println("Cart is Empty!");
            return;
        }

        double total = 0;

        System.out.println("\n============== FINAL BILL ==============");

        for (Map.Entry<Integer, Integer> entry : cart.entrySet()) {

            Product p = findProduct(entry.getKey());

            int qty = entry.getValue();

            double amount = p.getPrice() * qty;

            total += amount;

            System.out.println(
                    p.getName() + " x " + qty +
                    " = ₹" + amount);
        }

        double gst = total * 0.18;
        double finalAmount = total + gst;

        System.out.println("----------------------------------------");
        System.out.println("Subtotal     : ₹" + total);
        System.out.println("GST (18%)    : ₹" + gst);
        System.out.println("Final Amount : ₹" + finalAmount);
        System.out.println("----------------------------------------");
        System.out.println("Thank You For Shopping!");

        cart.clear();
    }

    // Main Method
    public static void main(String[] args) {

        initializeProducts();

        int choice;

        do {

            System.out.println("\n==================================");
            System.out.println("      ONLINE SHOPPING CART");
            System.out.println("==================================");
            System.out.println("1. View Products");
            System.out.println("2. Search Product");
            System.out.println("3. Add To Cart");
            System.out.println("4. View Cart");
            System.out.println("5. Update Quantity");
            System.out.println("6. Remove Item");
            System.out.println("7. Checkout");
            System.out.println("8. Exit");
            System.out.println("==================================");

            System.out.print("Enter Your Choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    viewProducts();
                    break;

                case 2:
                    searchProduct();
                    break;

                case 3:
                    addToCart();
                    break;

                case 4:
                    viewCart();
                    break;

                case 5:
                    updateQuantity();
                    break;

                case 6:
                    removeItem();
                    break;

                case 7:
                    checkout();
                    break;

                case 8:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 8);

        sc.close();
    }
}