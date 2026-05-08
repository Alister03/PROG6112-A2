/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.a2;
import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author Alister Dhunraj
 */
public class A2 {

    public static void main(String[] args) {
        Scanner kb = new Scanner(System.in);
        int choice = 0;

        System.out.println("Welcome to the Property Rental Application");
//Main app loop to keep app running during inputs
        while (true) {
            //menu
            System.out.println("\nPlease select an option:");
            System.out.println("1. Enter a new property for rent");
            System.out.println("2. Search for a rental property");
            System.out.println("3. Update a property");
            System.out.println("4. Delete a property");
            System.out.println("5. View Property Report");
            System.out.println("6. Exit Application");
            System.out.print("Enter your choice: ");
//handles menu options 
            if (kb.hasNextInt()) {
                choice = kb.nextInt();
            } else {
                System.out.println("Invalid input. Please enter a number.");
                kb.next();//invalid input 
                continue;
            }
//menu selections
            switch (choice) {
                case 1: Property.EnterPropertyUI(); break;
                case 2: Property.SearchPropertyUI(); break;
                case 3: Property.UpdatePropertyUI(); break;
                case 4: Property.DeletePropertyUI(); break;
                case 5: Property.PropertyRentalReport(); break;
                case 6: Property.ExitPropertyApplication(); break;
                default: System.out.println("Invalid option. Please select 1-6.");
            }
        }
    }
}

//  PROPERTY CLASS (Logic)
// Contains methods for the application unit tests
class Property {
    // Public list so the Test class can use it 
    public static ArrayList<PropertyModel> propertyList = new ArrayList<>();
    static Scanner kb = new Scanner(System.in);

    // methods used by unit tests
// Question 1.2 & 1.3 - Entering a new property
    public static void addProperty(PropertyModel p) {
        propertyList.add(p);
    }

    // Create object and add to list
    public static PropertyModel searchProperty(String id) {
        for (PropertyModel p : propertyList) {
            if (p.PropertyId.equalsIgnoreCase(id)) {
                return p;
            }
        }
        return null;
    }

    // Returns true if update was successful
    public static boolean updateProperty(String id, String newAddress, double newRent, String newAgent) {
        PropertyModel p = searchProperty(id);
        if (p != null) {
            p.PropertyAddress = newAddress;
            p.PropertyRentalAmount = newRent;
            p.AgentName = newAgent;
            return true;
        }
        return false;
    }

    // Returns true if delete was successful
    public static boolean deleteProperty(String id) {
        PropertyModel p = searchProperty(id);
        if (p != null) {
            propertyList.remove(p);
            return true;
        }
        return false;
    }

    
    // valid rental amount using the validatory method
    public static boolean validateRentalAmount(double amount) {
        return amount >= 1500;
    }

    //  UI methods

    public static void EnterPropertyUI() {
        System.out.println("\n~~~ ENTER NEW PROPERTY ~~~");
        System.out.print("Enter Property ID: ");
        String id = kb.nextLine();
        
        System.out.print("Enter Property Address: ");
        String address = kb.nextLine();
        
        double rent = 0;
        while (true) {
            System.out.print("Enter Monthly Rental Amount: ");
            if (kb.hasNextDouble()) {
                rent = kb.nextDouble();
                if (validateRentalAmount(rent)) break;
                // Question 1.3 - Validating for Rental Amount
                System.out.println("Error: Rental amount must be greater than or equal to R 1500.");
            } else {
                System.out.println("Error: Please enter a valid number.");
                kb.next();
            }
        }
        
        kb.nextLine(); 
        System.out.print("Enter Agent Name: ");
        String agent = kb.nextLine();
// Question 1.4 - Successful message
        addProperty(new PropertyModel(id, address, rent, agent));
        System.out.println("Property rental details have been successfully processed.\n");
    }
// question 1.5 - Searching saved property
    public static void SearchPropertyUI() {
        System.out.println("\n--- SEARCH PROPERTY ---");
        System.out.print("Enter Property ID to search: ");
        String searchId = kb.nextLine();
        
        PropertyModel p = searchProperty(searchId);
        
        if (p != null) {
            System.out.println("Property Found:");
            System.out.println("ID: " + p.PropertyId);
            System.out.println("Address: " + p.PropertyAddress);
            System.out.println("Rental Amount: R " + p.PropertyRentalAmount);
            System.out.println("Agent: " + p.AgentName);
        } else {
            System.out.println("Error: No property data could be found.");
        }
    }
// Question 1.6 - Update a property
    public static void UpdatePropertyUI() {
        System.out.println("\n~~~ UPDATE PROPERTY ~~~");
        System.out.print("Enter Property ID to update: ");
        String updateId = kb.nextLine();
        
        if (searchProperty(updateId) != null) {
            System.out.println("Property found. Enter new details:");
            
            System.out.print("Enter new Address: ");
            String addr = kb.nextLine();
            
            double rent = 0;
             while (true) {
                System.out.print("Enter new Monthly Rental Amount: ");
                if (kb.hasNextDouble()) {
                    rent = kb.nextDouble();
                    if (validateRentalAmount(rent)) break;
                    System.out.println("Error: Amount must be >= 1500.");
                } else { kb.next(); }
            }
            kb.nextLine(); 
            
            System.out.print("Enter new Agent Name: ");
            String agent = kb.nextLine();
            
            updateProperty(updateId, addr, rent, agent);
            System.out.println("Property updated successfully.");
        } else {
            System.out.println("Error: Property ID not found.");
        }
    }
// Question 1.7 - Deleting a property
    public static void DeletePropertyUI() {
        System.out.println("\n~~~ DELETE PROPERTY ~~~");
        System.out.print("Enter Property ID to delete: ");
        String deleteId = kb.nextLine();
        
        if (searchProperty(deleteId) != null) {
            System.out.print("Are you sure you want to delete this property? (y/n): ");
            String confirm = kb.nextLine();
            
            if (confirm.equalsIgnoreCase("y")) {
                deleteProperty(deleteId);
                System.out.println("Property has been deleted successfully.");
            } else {
                System.out.println("Delete has been cancelled.");
            }
        } else {
            System.out.println("Error: Property ID not found.");
        }
    }
 // Question 1.8 - Viewing Report
    public static void PropertyRentalReport() {
        System.out.println("\n~~~ PROPERTY RENTAL REPORT ~~~");
        System.out.println("-----------------------------------------------------------------");
        System.out.printf("%-10s %-20s %-15s %-15s%n", "ID", "ADDRESS", "RENTAL", "AGENT");
        System.out.println("-----------------------------------------------------------------");
        
        for (PropertyModel p : propertyList) {
            System.out.printf("%-10s %-20s R%-14.2f %-15s%n", p.PropertyId, p.PropertyAddress, p.PropertyRentalAmount, p.AgentName);
        }
        System.out.println("-----------------------------------------------------------------");
    }
 // Exiting Method
    public static void ExitPropertyApplication() {
        System.out.println("Exiting application. Goodbye!");
        System.exit(0);
    }
}

// PropertyModel Class (Requirement 1.2)
// Stores the data
class PropertyModel {
    public String PropertyId;
    public String PropertyAddress;
    public double PropertyRentalAmount;
    public String AgentName;
// Finding the index of the property
    public PropertyModel(String PropertyId, String PropertyAddress, double PropertyRentalAmount, String AgentName) {
        this.PropertyId = PropertyId;
        this.PropertyAddress = PropertyAddress;
        this.PropertyRentalAmount = PropertyRentalAmount;
        this.AgentName = AgentName;
    }
}