/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package loginandsignup;

import java.util.List;
import java.util.Scanner;


public class Adopter extends Users{
 
    private int ID;
    private String name; 
    private String location;
    private int age;
    private ContactInformation contactinfo;
    public List<AdoptionHistory> adoptionHistory; 
    private int adoptioncount;
    private static int counter = 0;
    private Request adopterRequest;
    private Adoption adoption;
    
    Scanner in = new Scanner(System.in);

    
    public Adopter(String username, String password, String role){
        super(username, password, role);
        ID = counter++;
        
    }

    public Adopter(String username, String password, String role,int ID, String name, String location, int age, ContactInformation contactinfo, List<AdoptionHistory> adoptionHistory) {
        super(username, password, role);
        this.ID = ID;
        this.name = name;
        this.location = location;
        this.age = age;
        this.contactinfo = contactinfo;
        this.adoptionHistory = adoptionHistory;
    }
    
    
   

    
    
  
     
    
   
   
   public void displayPets(List<shelterImplementation> shelterList){
       for(shelterImplementation shelter: shelterList){
           System.out.println("Shelter " + shelter.getName() + "has these pets:");
           for(Pet pet: shelter.getPets()){
               System.out.println("Pet name: " + pet.getName());
               System.out.println("Pet age: " + pet.getAge());
               System.out.println("Pet species: " + pet.getSpecies());
               System.out.println("Pet breed: " + pet.getBreed());
               System.out.println("Pet health status: " + pet.getHealthStatus());
           }
       }
   }
    
    /**
     *
     * @return  */
    public void sendrequest() {
       
        System.out.println("Please fill out information regarding the pet you want to adopt.");
        System.out.println("Enter the species of the pet:");
        String species = in.nextLine();
       
        System.out.println("Enter the breed of the pet:");
        String breed = in.nextLine();
        
        System.out.println("Enter the age of the pet:");
        int petAge = in.nextInt();
        in.nextLine();
        
        System.out.println("Enter Shelter Location:");
        String location = in.nextLine();
        
        adopterRequest = new Request(species,breed,location,false,petAge);
        adoption = new Adoption(this);
        
    }

    public Request getAdopterRequest() {
        
        return adopterRequest;
    }
    
    

    
    
    public void displayRequestStatus(){
        try{
        System.out.println(this.adopterRequest.isStatus());
        } catch(NullPointerException e){
            System.out.println("Request Status is pending.");
        }
    }
    
    
    public void editAdopterProfile(){
         boolean validChoice = false; // Tracks if the user input is valid
    
    while (!validChoice) { // Loop until the user enters a valid choice
        System.out.println("Please choose which profile detail you want to edit:");
        System.out.println("1. Name");
        System.out.println("2. Contact Information");
        System.out.println("3. location");
        System.out.println("4. age");

        int choice = in.nextInt();
        in.nextLine(); // Consume newline

        switch(choice) {
            case 1: {
                System.out.println("Please enter the changed name:");
                String adopterName = in.nextLine();
                this.setName(adopterName);
                System.out.println("Your name has been updated successfully.");
                validChoice = true; // Exit the loop
                break;
            }
            case 2: {
                if(this.contactinfo == null){
                    System.out.println("You haven't uploaded any contact information yet.");
                    System.out.println("Enter your phone number: ");
                    int phoneNumber = in.nextInt();
                    String str = String.valueOf(phoneNumber);
                    this.contactinfo.setPhonenumber(str); // Update phone number
                    System.out.println("Your phone number has been updated successfully.");
                    
                    System.out.println("Enter your new email:");
                    String email = in.nextLine();
                        while (!email.contains("@") || !email.endsWith(".com")) {
                                
                                System.out.println("Invalid email format! Please re-enter:");
                                email = in.nextLine();
                            }
                    this.contactinfo.setEmailaddress(email); // Update email
                    System.out.println("Your email has been updated successfully.");
                    
                     System.out.println("Enter your new address:");
                     String address = in.nextLine();
                     this.contactinfo.setAddress(address); // Update address
                     System.out.println("Your address has been updated successfully.");
                    
                }else{
                boolean validContactChoice = false;
                while (!validContactChoice) { 
                    System.out.println("Which contact information would you like to edit?");
                    System.out.println("1. Phone Number");
                    System.out.println("2. Email");
                    System.out.println("3. Address");

                    int contactChoice = in.nextInt();
                    in.nextLine(); // Consume newline

                    switch(contactChoice) {
                        case 1: {
                            System.out.println("Enter your new phone number:");
                            int phoneNumber = in.nextInt();
                            String str = String.valueOf(phoneNumber);
                            this.contactinfo.setPhonenumber(str); // Update phone number
                            System.out.println("Your phone number has been updated successfully.");
                            validContactChoice = true; // Exit inner loop
                            break;
                        }
                        case 2: {
                            System.out.println("Enter your new email:");
                            String email = in.nextLine();
                            while (!email.contains("@") || !email.endsWith(".com")) {
                                System.out.println("Invalid email format! Please re-enter:");
                                email = in.nextLine();
                            }
                            this.contactinfo.setEmailaddress(email); // Update email
                            System.out.println("Your email has been updated successfully.");
                            validContactChoice = true; // Exit inner loop
                            break;
                        }
                        case 3: {
                            System.out.println("Enter your new address:");
                            String address = in.nextLine();
                            this.contactinfo.setAddress(address); // Update address
                            System.out.println("Your address has been updated successfully.");
                            validContactChoice = true; // Exit inner loop
                            break;
                        }
                        default: {
                            System.out.println("Invalid choice. Please choose 1, 2, or 3.");
                        }
                    }
                }
                validChoice = true; // Exit outer loop after valid submenu choice
                break;
            }
            }
            case 3:{
                System.out.println("Enter your new location:");
                String newLocation = in.nextLine();
                this.setLocation(newLocation);
            }
            case 4:{
                System.out.println("Enter your new age:");
                int newAge = in.nextInt();
                checkAge();
                in.nextLine();
                this.setAge(newAge);
            }
            default: {
                System.out.println("Invalid choice. Please choose 1 or 2.");
            }
        }
    }
    }
    
    public void checkAge() {
    try {
        if (this.age == 0) {
            System.out.println("You haven't uploaded your age yet.");
        } else {
            // Check if age is a valid number (this is just a simple condition)
            if (this.age <= 0) {
                throw new IllegalArgumentException("Age must be a positive number.");
            }
            System.out.println("Age: " + this.age);
        }
    } catch (NumberFormatException e) {
        System.out.println("Invalid input! Age must be a number.");
    } catch (IllegalArgumentException e) {
        System.out.println(e.getMessage());
    }
}

    
    public  void displayAdoptionHistory(){
        if(this.adoptionHistory == null){
            System.out.println("Your Adoption History is Empty, you haven't adopted any pets.");
        }else{
            for(AdoptionHistory history: adoptionHistory){
                history.displayAdoptionDetails();
            }
        }
    }
    
   
    
    public void displayAdopterProfileInfo(){
        System.out.println("Your profile Details:");
        System.out.println("Username: " + this.username);
        if(this.name == null){
            System.out.println("You haven't uploaded your full name yet.");
        }else
            System.out.println("Name: " + this.name);
        if(this.age == 0)
            System.out.println("You haven't uploaded your age yet.");
        else
            System.out.println("Age: " + this.age);
        if(this.location == null)
            System.out.println("You haven't uploaded your location yet.");
        else
            System.out.println("Location: " + this.location);
        if(this.contactinfo == null){
            System.out.println("You haven't uploaded your contact information yet.");
        }else{
            System.out.println("Contact Information: ");
            this.contactinfo.displayContactInformation();
        }
    }
    
    
        
       



    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

   

    public int getAdoptioncount() {
        return adoptioncount;
    }

    public void setAdoptioncount() {
        this.adoptioncount++;
    }

    public ContactInformation getContactinfo() {
        return contactinfo;
    }

    public void setContactinfo(ContactInformation contactinfo) {
        this.contactinfo = contactinfo;
    }

    public List<AdoptionHistory> getAdoptionHistory() {
        return adoptionHistory;
    }

    public void setAdoptionHistory(List<AdoptionHistory> adoptionHistory) {
        this.adoptionHistory = adoptionHistory;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
    
    
  
    }
    
    

   
    
        
    

