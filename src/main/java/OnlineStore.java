import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class OnlineStore {

    static ArrayList<Products> inventory = new ArrayList<>();
    static  ArrayList<Products> cart = new ArrayList<>();


    public static void main(String[] args) {

        loadInventory();
        Scanner scanner = new Scanner(System.in);
        boolean running =  true;

        while(running){
            System.out.println("Welcome to the online store");
            System.out.println("1) Display Products");
            System.out.println("2) Display Cart");
            System.out.println("3) Exit");
            System.out.println("Please choose an option");

            String choice = scanner.nextLine();

            switch (choice){
                case "1":
                    displayProductsScreen(scanner);
                    break;
                case "2":
                    displayCartScreen(scanner);
                    break;
                case "3":
                    running = false;
                    break;
                default:
                    System.err.println("Invalid Option");
            }

        }





    }

    private static void displayProductsScreen(Scanner scanner) {

    }

    private static void displayCartScreen(Scanner scanner) {
    }

    // Here is the inventory reader
    public static void loadInventory() {
        try {
            BufferedReader reader = new BufferedReader(new FileReader("src/main/resources/" + "products.csv"));
            reader.readLine();


            String input;

            while ((input = reader.readLine()) != null) {
                String[] parts = input.split("\\|");

                String sku = parts[0];
                String name = parts[1];
                double price = Double.parseDouble(parts[2]);
                String department = parts[3];

                Products product = new Products(sku, name, price, department);


                inventory.add(product);


            }
            reader.close();
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
    //Search Method
    public static void searchProducts(ArrayList<Products> products, String searchText) {
        searchText = searchText.toLowerCase();

        for (Products product : products) {
            if (product.getName().toLowerCase().contains(searchText)||product.getDepartment().toLowerCase().contains(searchText)||
                    String.valueOf(product.getPrice()).contains(searchText)){

                System.out.println(product.getSku()+ "|" + product.getName() + "|" + "$" + product.getPrice() + "|" + product.getDepartment());
            }

        }


    }
    //To find products
    public static Products findProductsBySku(String sku){
        for (Products product : inventory ){
            if (product.getSku().equalsIgnoreCase(sku)){
                return product;
            }
        }
        return null;
    }
}
