import java.util.Scanner;
import java.util.ArrayList;
 
public class ACT2arrayList {
    static ArrayList<String> products = new ArrayList<String>();
    static ArrayList<Double> prices = new ArrayList<Double>();
    static ArrayList<Integer> quantities = new ArrayList<Integer>();
    static int product_index;
    static Scanner sc = new Scanner(System.in);
    public static void main (String[] args) {
        int option;
        products.add(0, "");
        prices.add(0, 0.0);
        quantities.add(0, 0);
       
        do {
            System.out.println("=== PRODUCT INVENTORY MENU ===");
            System.out.println("1. Add Product");
            System.out.println("2. Remove Product");
            System.out.println("3. Update Quantity");
            System.out.println("4. Search Product");
            System.out.println("5. Display all products");
            System.out.println("6. Total Inventory Value");
            System.out.println("7. Exit ");
            System.out.print("Choose an option: ");
            option = sc.nextInt();
            sc.nextLine();
 
            switch (option) {
                case 1:
                    add_product();
                    break;
                case 2:
                    remove_product();
                    break;
                case 3:
                    update_quantity();
                    break;
                case 4:
                    search_product();
                    break;
                case 5:
                    display_all_product();
                    break;
                case 6:
                    total_inventory();
                    break;
                case 7:
                    System.out.print("Thank you! Goodbye!");
                    break;
            }
        }while (option != 7); sc.close();
    }
    static void add_product() {
        String product;
        double price;
        int quantity;
        System.out.println(" ");
        System.out.println("=== Add Product ===");
        System.out.print("Enter Product: ");
        product = sc.nextLine();
        products.add(product);
        System.out.print("Enter Price: ");
        price = sc.nextDouble();
        prices.add(price);
        System.out.print("Enter Quantity: ");
        quantity = sc.nextInt();
        quantities.add(quantity);
        System.out.println("Product added successfully!");
        System.out.println(" ");
    }
    static void remove_product() {
        String toRemove;
        System.out.print("Enter product name to remove: ");
        toRemove = sc.nextLine();
        if (products.contains(toRemove)) {
            product_index = products.indexOf(toRemove);
            products.remove(product_index);
            prices.remove(product_index);
            quantities.remove(product_index);
            System.out.println("Product removed!");
        } else {
            System.out.println("Product not found");
            System.out.println("");
        }
    }
    static void update_quantity() {
        String productQTYupdate;
        int newQty;
        System.out.print("Enter product name to update: ");
        productQTYupdate = sc.nextLine();
        if (products.contains(productQTYupdate)) {
            product_index = products.indexOf(productQTYupdate);
            System.out.print("Enter new quantity: ");
            newQty = sc.nextInt();
            quantities.remove(product_index);
            quantities.add(product_index, newQty);
        } else {
            System.out.println("Product not found");
            System.out.println("");
        }
    }
    static void search_product() {
        String searchProduct;
        System.out.print("Enter product name to search: ");
        searchProduct = sc.nextLine();
        if (products.contains(searchProduct)) {
            product_index = products.indexOf(searchProduct);
            System.out.println("Product Found:");
            System.out.println("Name: " + products.get(product_index));
            System.out.println("Price: " + prices.get(product_index));
            System.out.println("Quantity: " + quantities.get(product_index));
            System.out.println("");
        } else {
            System.out.println("Product not found");
            System.out.println("");
        }
    }
    static void display_all_product() {
        System.out.println(" ");
        System.out.println("=== Product List ===");
        for (int i = 1; i < products.size(); i++) {
            System.out.println(i + ". " + products.get(i) + " | " +"Php "+ prices.get(i) + " | " +"Qty: "+ quantities.get(i));
        }
        System.out.println(" ");
    }
    static void total_inventory() {
        int sumPrice = 0;
        int sumQTY = 0;
        for (int j = 0; j < prices.size(); j++) {
            sumPrice += prices.get(j);
        }
        for (int j = 0; j < quantities.size(); j++){
            sumQTY += quantities.get(j);
        }
        System.out.println(" ");
        System.out.println("Total Inventory Value: PHP" + (sumPrice * sumQTY));
        System.out.println(" ");
    }
}
