/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Admin
 */
import java.util.ArrayList;
import java.util.Scanner;

public class Product {
    // Product attributes
    public String code;
    public String name;
    public String category;
    public String warranty;
    public double price;
    public int stock;
    public String supplier;
    
    // Static list to store all products
    public static ArrayList<Product> productList = new ArrayList<>();
    public static Scanner scanner = new Scanner(System.in);
    
    // Constructor
    public Product(String code, String name, String category, String warranty, 
                   double price, int stock, String supplier) {
        this.code = code;
        this.name = name;
        this.category = category;
        this.warranty = warranty;
        this.price = price;
        this.stock = stock;
        this.supplier = supplier;
    }
    
    // Getters
    public String getCode() { return code; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public String getWarranty() { return warranty; }
    public double getPrice() { return price; }
    public int getStock() { return stock; }
    public String getSupplier() { return supplier; }
    
    // Setters
    public void setWarranty(String warranty) { this.warranty = warranty; }
    public void setPrice(double price) { this.price = price; }
    public void setStock(int stock) { this.stock = stock; }
    
    // ============ All Working Methods ============
    
    // Save a new product
    public static void SaveProduct() {
        System.out.println("\nCAPTURE A NEW PRODUCT");
        
        System.out.print("Enter the product code: ");
        String code = scanner.nextLine();
        
        System.out.print("Enter the product name: ");
        String name = scanner.nextLine();
        
        // Product Category Selection with validation
        int categoryChoice = 0;
        boolean validCategory = false;
        String category = "";
        
        while (!validCategory) {
            System.out.println("\nSelect the product category:");
            System.out.println("Desktop Computer - 1");
            System.out.println("Laptop - 2");
            System.out.println("Tablet - 3");
            System.out.println("Printer - 4");
            System.out.println("Gaming Console - 5");
            System.out.print("Product Category >> ");
            
            try {
                categoryChoice = Integer.parseInt(scanner.nextLine());
                
                switch (categoryChoice) {
                    case 1: category = "Desktop Computer"; validCategory = true; break;
                    case 2: category = "Laptop"; validCategory = true; break;
                    case 3: category = "Tablet"; validCategory = true; break;
                    case 4: category = "Printer"; validCategory = true; break;
                    case 5: category = "Gaming Console"; validCategory = true; break;
                    default: System.out.println("Invalid category. Please enter 1-5.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number between 1 and 5.");
            }
        }
        
        // Product Warranty Selection
        System.out.print("\nIndicate the product warranty.");
        System.out.print("\nEnter (1) for 6 months or any other key for 2 years: ");
        String warrantyInput = scanner.nextLine();
        String warranty = warrantyInput.equals("1") ? "6 months" : "2 years";
        
        System.out.print("Enter the price for " + name + " >> ");
        double price = Double.parseDouble(scanner.nextLine());
        
        System.out.print("Enter the stock level for " + name + " >> ");
        int stock = Integer.parseInt(scanner.nextLine());
        
        System.out.print("Enter the supplier for " + name + " >> ");
        String supplier = scanner.nextLine();
        
        // Create and add product
        Product product = new Product(code, name, category, warranty, price, stock, supplier);
        productList.add(product);
        
        System.out.println("\nProduct details has been saved successfully!!!");
    }
    
    // Search for a product
    public static void SearchProduct() {
        System.out.print("\nPlease enter the product code to search: ");
        String code = scanner.nextLine();
        
        Product found = findProductByCode(code);
        
        if (found != null) {
            System.out.println("\nPRODUCT SEARCH RESULTS");
            System.out.println("PRODUCT CODE: " + found.getCode());
            System.out.println("PRODUCT NAME: " + found.getName());
            System.out.println("PRODUCT CATEGORY: " + found.getCategory());
            System.out.println("PRODUCT WARRANTY: " + found.getWarranty());
            System.out.println("PRODUCT PRICE: R " + found.getPrice());
            System.out.println("PRODUCT STOCK LEVELS: " + found.getStock());
            System.out.println("PRODUCT SUPPLIER: " + found.getSupplier());
        } else {
            System.out.println("\nThe product cannot be located. Invalid Product");
        }
    }
    
    // Update product details
    public static void UpdateProduct() {
        System.out.print("\nPlease enter the product code to update: ");
        String code = scanner.nextLine();
        
        Product found = findProductByCode(code);
        
        if (found != null) {
            System.out.println("\nUpdating product: " + found.getName());
            
            System.out.print("Update the warranty? (y) Yes, (n) No: ");
            String updateWarranty = scanner.nextLine();
            if (updateWarranty.equalsIgnoreCase("y")) {
                System.out.print("Enter (1) for 6 months or any other key for 2 years: ");
                String warrantyInput = scanner.nextLine();
                found.setWarranty(warrantyInput.equals("1") ? "6 months" : "2 years");
            }
            
            System.out.print("Update the product price? (y) Yes, (n) No: ");
            String updatePrice = scanner.nextLine();
            if (updatePrice.equalsIgnoreCase("y")) {
                System.out.print("Enter the new price for " + found.getName() + " >> ");
                double newPrice = Double.parseDouble(scanner.nextLine());
                found.setPrice(newPrice);
            }
            
            System.out.print("Update the stock level? (y) Yes, (n) No: ");
            String updateStock = scanner.nextLine();
            if (updateStock.equalsIgnoreCase("y")) {
                System.out.print("Enter the new stock level for " + found.getName() + " >> ");
                int newStock = Integer.parseInt(scanner.nextLine());
                found.setStock(newStock);
            }
            
            System.out.println("\nProduct details has been updated successfully!!!");
        } else {
            System.out.println("\nProduct not found. Update failed.");
        }
    }
    
    // Delete a product
    public static void DeleteProduct() {
        System.out.print("\nPlease enter the product code to delete: ");
        String code = scanner.nextLine();
        
        Product found = findProductByCode(code);
        
        if (found != null) {
            System.out.print("Are you sure you want to delete this product? (y/n): ");
            String confirm = scanner.nextLine();
            
            if (confirm.equalsIgnoreCase("y")) {
                productList.remove(found);
                System.out.println("\nProduct has been deleted successfully!");
            } else {
                System.out.println("\nDeletion cancelled.");
            }
        } else {
            System.out.println("\nProduct not found. Deletion failed.");
        }
    }
    
    // Print report
    public static void PrintReport() {
        if (productList.isEmpty()) {
            System.out.println("\nNo products in the system.");
            return;
        }
        
        System.out.println("\nPRODUCT REPORT");
        
        double totalValue = 0;
        int productCount = 0;
        
        for (Product p : productList) {
            productCount++;
            System.out.println("\nPRODUCT " + productCount);
            System.out.println("PRODUCT CODE: " + p.getCode());
            System.out.println("PRODUCT NAME: " + p.getName());
            System.out.println("PRODUCT CATEGORY: " + p.getCategory());
            System.out.println("PRODUCT WARRANTY: " + p.getWarranty());
            System.out.println("PRODUCT PRICE: R " + p.getPrice());
            System.out.println("PRODUCT STOCK LEVELS: " + p.getStock());
            System.out.println("PRODUCT SUPPLIER: " + p.getSupplier());
            
            totalValue += p.getPrice() * p.getStock();
        }
        
        System.out.println("\nTOTAL PRODUCT COUNT: " + productCount);
        System.out.println("TOTAL PRODUCT VALUE: R " + totalValue);
        System.out.println("AVERAGE PRODUCT VALUE: R " + String.format("%.2f", totalValue / productCount));
    }
    
    // Helper method to find product by code
    public static Product findProductByCode(String code) {
        for (Product p : productList) {
            if (p.getCode().equalsIgnoreCase(code)) {
                return p;
            }
        }
        return null;
    }
}