/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Admin
 */
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("BRIGHT FUTURE TECHNOLOGIES APPLICATION");
        System.out.print("Enter (1) to launch menu or any other key to exit: ");
        String initialChoice = scanner.nextLine();
        
        if (!initialChoice.equals("1")) {
            System.out.println("Exiting application...");
            scanner.close();
            return;
        }
        
        boolean running = true;
        
        while (running) {
            displayMenu();
            System.out.print("Please select one of the following menu items: ");
            String choice = scanner.nextLine();
            
            switch (choice) {
                case "1":
                    Product.SaveProduct();
                    break;
                case "2":
                    Product.SearchProduct();
                    break;
                case "3":
                    Product.UpdateProduct();
                    break;
                case "4":
                    Product.DeleteProduct();
                    break;
                case "5":
                    Product.PrintReport();
                    break;
                case "6":
                    System.out.println("Exiting Application...");
                    running = false;
                    continue;
                default:
                    System.out.println("Invalid choice. Please try again.");
                    continue;
            }
            
            // After each operation, ask to return to menu or exit
            System.out.print("\nEnter (1) to launch menu or any other key to exit: ");
            String returnChoice = scanner.nextLine();
            if (!returnChoice.equals("1")) {
                System.out.println("Exiting Application...");
                running = false;
            }
        }
        
        scanner.close();
    }
    
    public static void displayMenu() {
        System.out.println("-- MENU--");
        System.out.println("(1) Capture a new product");
        System.out.println("(2) Search for a product");
        System.out.println("(3) Update a product");
        System.out.println("(4) Delete a product");
        System.out.println("(5) Print report");
        System.out.println("(6) Exit Application");
    }
}