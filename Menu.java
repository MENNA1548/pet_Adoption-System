/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package loginandsignup;

import java.util.Scanner;

/**
 *
 * @author admin
 */
public class Menu {
    
    private int choice;
    Admin MainAdmin = new Admin("admin", "123", "admin");
    Scanner in = new Scanner(System.in);
    private char answer;
    private boolean validChoice = false;
    int id;
    

    public Menu() {
    }
    
    
    public void SignUpandLoginMenu() {
    System.out.println("Welcome to Adorapet!");

    System.out.println("Choose to login or sign-up.");
    System.out.println("/////////////////////////////");
    System.out.println("//////// 1. Sign-Up /////////");
    System.out.println("//////// 2. Login   /////////");
    System.out.println("/////////////////////////////");
    
   
    
    Users user = new Users(MainAdmin);

    choice = in.nextInt();
    in.nextLine();  // Consume the newline

    switch (choice) {
        case 1: {
            validChoice = true;
            user.SignUp();  // Ensure SignUp manages its flow properly
            break;
        }
        case 2: {
            validChoice = true;
            user.Login();  // Get login success status
            break;
        }
        default: {
            System.out.println("Invalid choice entered. Please enter 1 or 2 for Sign-Up or Login.");
            break;
        }
    }
}

    
    
    public void AdminMenu(Admin MainAdmin){
       
       do {
                boolean validChoice = false;
                // Display menu options with System.out.print() for each line
                System.out.println("//////////////////////////////////////////");
                System.out.println("/////     1. Add Shelter             /////");
                System.out.println("/////     2. Edit Shelter            /////");
                System.out.println("/////     3. Delete Shelter          /////");
                System.out.println("/////     4. Add Pets To Shelters    /////");
                System.out.println("/////     5. Print Shelter           /////");
                System.out.println("/////     6. Delete Adopter          /////");
                System.out.println("/////     7. View Analytics          /////");
                System.out.println("/////     8. Display Total Adoptions /////");
                System.out.println("//////////////////////////////////////////");

                // Get user input
                choice = in.nextInt();
                in.nextLine(); // Consume the newline character

                // Process user input
                switch (choice) {
                    case 1: {
                        MainAdmin.addShelter();
                        validChoice = true;
                        break;
                    }
                    case 2: {
                        System.out.println("Enter the shelter detail you want to change:");
                        String want = in.nextLine().toLowerCase();
                        System.out.println("Enter the updated detail:");
                        String change = in.nextLine().toLowerCase();
                        MainAdmin.edit_shelter(want, change);
                        validChoice = true;
                        break;
                    }
                    case 3: {
                        System.out.println("Enter Shelter id you want to delete: ");
                        int id = in.nextInt();
                        in.nextLine();
                        MainAdmin.delete_shelter(id);
                        validChoice = true;
                        break;
                    }
                    case 4: {
                        MainAdmin.add_pet_to_shelter();
                        validChoice = true;
                        break;
                    }
                    case 5: {
                        MainAdmin.print_shelters();
                        validChoice = true;
                        break;
                    }
                    case 6: {
                        System.out.println("Enter id of adopter you want to delete:");
                        id = in.nextInt();
                        in.nextLine();
                        MainAdmin.delete_adopter(id);
                        validChoice = true;
                        break;
                    }
                    case 7: {
                        MainAdmin.displayAnalytics(MainAdmin.getShelters());
                        validChoice = true;
                        break;
                    }
                    case 8:{
                        Adoption.displayAllAdoptions();
                    }
                    default: {
                        // Invalid choice entered, re-prompt the user
                        System.out.println("Invalid choice entered. Please enter a valid choice (1-8).");
                        break; // Keeps the menu open for re-entry
                    }
                }
            

            // Ask user if they want to perform another operation
            System.out.print("Would you like to perform another operation? (y/n): ");
            answer = in.next().charAt(0);

        } while (answer == 'y' || answer == 'Y');
    }
    
    public void AdopterMenu() {
    // Ensure user is correctly casted to Adopter
    
    

    do {
        // Reset validChoice to false each time to allow re-prompting until valid choice is made
        boolean validChoice = false;
        
        Users users = new Users();

        System.out.println("///////////////////////////////////////");
        System.out.println("/////  1. Edit Personal Details    /////");
        System.out.println("/////  2. Display Profile Details  /////");
        System.out.println("/////  3. Send Adoption Request    /////");
        System.out.println("/////  4. Display Pets             /////");
        System.out.println("/////  5. Search for pets          /////");
        System.out.println("/////  6. Display Adoption History /////");
         System.out.println("///// 7. Display Request Status   /////");
        System.out.println("////////////////////////////////////////");
        System.out.print("Enter your choice: ");

        choice = in.nextInt();
        in.nextLine(); // Consume the newline character after the choice

        switch (choice) {
            case 1:
                // Edit adopter's profile
                Adopter.currentAdopter.editAdopterProfile();
                validChoice = true;
                break;
            case 2:
                // Display adopter's profile
                Adopter.currentAdopter.displayAdopterProfileInfo();
                validChoice = true;
                break;
            case 3:
                // Send adoption request
                Adopter.currentAdopter.sendrequest();
                        
                validChoice = true;
                break;
            case 4:{
                // Display adoption history (assuming it's implemented in Adopter)
                Adopter.currentAdopter.displayPets(MainAdmin.getShelters());
                validChoice = true;
                break;
            }
            case 6:{
                Adopter.currentAdopter.displayAdoptionHistory();
                validChoice = true;
                break;
            }
            case 7:{
                Adopter.currentAdopter.displayRequestStatus();
                validChoice = true;
                break;
            }
            default:
                System.out.println("Invalid choice entered. Please enter 1, 2, 3,4,5,6 or 7.");
                break;
        }

        // Ask if the user wants to perform another operation
        if (validChoice) {
            System.out.print("Would you like to perform another operation? (y/n): ");
            answer = in.next().charAt(0);
            in.nextLine(); // Consume the newline
        } else {
            answer = 'n'; // Exit if invalid choice
        }

    } while (answer == 'y' || answer == 'Y');
}


    
}
       
       
       
           

