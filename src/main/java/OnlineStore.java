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

        String searchName = "";

        while (!searchName.equalsIgnoreCase("0")) {
            System.out.println("Enter a Product name, price or department. Press 0 to exit");
            searchName = scanner.nextLine();

            if (!searchName.equalsIgnoreCase("0")){
                searchProducts(inventory, searchName);
            }


        }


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
}
