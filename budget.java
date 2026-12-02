import java.io.*;
import java.util.*;

class budget {
    public static void main(String[] args) {

        Scanner p = new Scanner(System.in);

        int budget = 5000;
        int total = 0;
        int count = 0;

        while(total < budget) {

            System.out.println("Enter product name:");
            String name = p.nextLine();

            System.out.println("Enter product price:");
            int price = p.nextInt();
            p.nextLine();

            if(price <= 0) {
                System.out.println("Invalid product price");
            }
            else if(total + price <= budget) {

                total = total + price;
                count++;

                System.out.println("Product: " + name);
                System.out.println("Price: " + price);
                System.out.println("Total: " + total);

                if(total == budget) {
                    System.out.println("Budget is Reached");
                }
                else {
                    System.out.println("Available Budget: " + (budget - total));
                }
            }
            else {
                System.out.println("Product Removed: " + name);
                System.out.println("Budget Exceeded");
                System.out.println("Available Budget: " + (budget - total));
            }
        }
        
        System.out.println("\nShopping Completed");
        System.out.println("Total Products Added: " + count);
        System.out.println("Final Shopping Amount: " + total);
        System.out.println("Remaining Budget: " + (budget - total));

        p.close();
    }
}