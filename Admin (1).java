/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package loginandsignup;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


/**
 *
 * @author admin
 */
public class Admin extends Users {
    
   private analytics report = new analytics();
   public  List<shelterImplementation>shelters ;
   private Duration duration_per_shelter; 
   private int id;
   public boolean RequestManager;

    public List<shelterImplementation> getShelters() {
        return shelters;
    }

    public void setShelters(List<shelterImplementation> shelters) {
        this.shelters = shelters;
    }
  
   
   

    

    public Admin(String username, String password, String role) {
        this.username = username;
        this.password = password;
        this.role = role;
        
        shelters = new ArrayList<>();
    }
   
   
    
  

    //shelters and pets management
    private shelterImplementation get_shelter_with_least(){
      int min=Integer.MAX_VALUE,index_of_shelter=0;
      if (shelters.isEmpty()) {
        System.out.println("there is no shelters add one first");
        addShelter();
        return shelters.get(0);
      }else{
      for (int i = 0; i < shelters.size(); i++) {//get the shelter with least amount of pets
        if (shelters.get(i).getAvailablePets().size()<min) {
          index_of_shelter=i;
          min=shelters.get(i).getAvailablePets().size();
        }
       }
       return shelters.get(index_of_shelter);
      }
       
    }




    public void add_pet_to_shelter(){
      Scanner scanner = new Scanner(System.in);
          shelterImplementation shelterWithLeast = get_shelter_with_least();
          boolean idExists;
          System.out.println("Enter Pet ID: ");
          do {
            idExists=false;
            id = scanner.nextInt();
            scanner.nextLine();
            for (Pet p : shelterWithLeast.getAvailablePets()) {
              if (p.getId() == id) {
                  System.out.println("Id already exists, enter another one:");
                  idExists = true; // ID exists, so ask again
                  break;
              }
            }
          } while (idExists);
          Pet pet = new Pet(id);
          pet.addPet();
          shelterWithLeast.getAvailablePets().add(pet);
    }

    


    public void addShelter(){
        Scanner scanner = new Scanner(System.in);
          boolean doubleId;
         System.out.println("enter Id");
          do {
          doubleId = false;
          id=scanner.nextInt();
          scanner.nextLine(); // Consume the leftover newline
          for (shelterImplementation i : shelters) {
            if (i.getId()==id) {
              doubleId=true;
              System.out.println("Id already exists, enter another one:");
              break;
            }
          }
        } while (doubleId);
        shelterImplementation s = new shelterImplementation(id);
        s.addShelter();
        shelters.add(s);
        
      }
    
      
    public void edit_shelter(String what,String change){
      Scanner scanner = new Scanner(System.in);
      System.out.println("enter the shelter's id");
      id=scanner.nextInt();
      scanner.nextLine(); // Consume the leftover newline
      boolean nofonudID=false;
      if (shelters.isEmpty()) {
        nofonudID=true;
      }else{
      for (shelterImplementation element : shelters) {
        if (element.getId()==id) {
          element.editShelter(what,change);
          nofonudID=false;
          break;
        }else{
            nofonudID=true;
            System.out.println("There is no shelter with such ID.");
        }
    }
  }
  if (nofonudID) {
    System.out.println("no shelter exist with the entered id");
  }
    }
     
      
    
   public void delete_shelter(int id){
    if (shelters.isEmpty()) {
      System.out.println("there is no shelters to remove");
    }else{
        for (shelterImplementation element : shelters) {
        if (element.getId()==id) {
          shelters.remove(element);
    }
   }
  }
   }


   public void print_shelters(){
    if (shelters.isEmpty()) {
      System.out.println("there is no shelters add one first");
        addShelter();
        for (shelterImplementation element : shelters) {
          System.out.println("shelter with id: "+element.getId()+" and name --: "+element.getName()+" has ");
          System.out.println(element.getAvailablePets());
        }
        }else{
            for (shelterImplementation element : shelters) {
              System.out.println("shelter with id: "+element.getId()+" and name --: "+element.getName()+" has ");
              System.out.println(element.getAvailablePets());
        }
     }
   }
   
   //request management
   public boolean managerequest(Request request,Adopter a){
    report.setNumOfRequests();
    boolean petNotFind=false;
    boolean NoPets=false;
    for (shelterImplementation element : shelters) {
    if (element.getLocation().equals(request.getShelterLocation())) {
      if (element.getAvailablePets().isEmpty()) {
        NoPets=true;
      }else{
      NoPets=false;
      for (Pet pet : element.getAvailablePets()) {
        if (pet.getSpecies().equalsIgnoreCase(request.getPetspecies())&&pet.getBreed().equalsIgnoreCase(request.getPetbreed())&&pet.getAge()==request.getPetAge()) {
        petNotFind =false;        
        report.set_adopted_pets(pet.getSpecies());
        request.setStatus(true);
        pet.setEnd(null);
        duration_per_shelter=Duration.between(pet.getStart(), pet.getEnd());
        element.set_duration(duration_per_shelter);
        element.getAvailablePets().remove(pet);
        element.removepet(pet.getId());
        report.setNum_of_adoptions_shelters(element);
        a.setAdoptioncount();
        return request.isStatus();
        }else{petNotFind=true;}
      }
    }
    } 
  }
  if (NoPets) {
    System.out.println("no pets avaible right now in this location try another location or come back later");
    return request.isStatus();
  }
  if (petNotFind) {
    System.out.println("sorry, we did not find a pet you want");
    return request.isStatus();
  }
  System.out.println("no shelters avaible right now come back later");
   return request.isStatus();
  }


 

  public void delete_adopter(int id){
    for(Adopter adopter: adopters){
        if(adopter.getID() == id)
            adopters.remove(adopter);
        else
            System.out.println("No Adopter with such id exists.");
    }
   }

    public analytics getReport() {
        return report;
    }

    public void setReport(analytics report) {
        this.report = report;
    }
  
  public void displayAnalytics(List<shelterImplementation> shelters) {
        System.out.println("---- Analytics Report ----");

        // 1. Display Number of Adoptions per Shelter
        System.out.println("Number of Adoptions per Shelter:");
        report.getNum_of_adoptions_shelters(shelters);

        // 2. Display Monthly Adoption Trends
        System.out.println("\nMonthly Adoption Trends:");
        report.get_monthely_trinds();

        // 3. Display Most Adopted Pets
        System.out.println("\nMost Adopted Pets:");
        report.get_most_adopted();

        // 4. Display Number of Pets in Each Shelter
        System.out.println("\nNumber of Pets in Each Shelter:");
        report.num_of_pets_in_shelter(shelters);

        // 5. Display Number of Requests
        System.out.println("\nTotal Number of Requests: " + report.get_num_of_requests());

        // 6. Display Adoption Rate for Each Shelter
        System.out.println("\nAdoption Rates for Each Shelter:");
        for (shelterImplementation shelter : shelters) {
            System.out.printf("Shelter %s (ID: %d): %.2f%%\n", 
                shelter.getName(), 
                shelter.getId(), 
                report.adoption_rate(shelter) * 100
            );
        }

        // 7. Display Average Time Pets Spend in Each Shelter
        System.out.println("\nAverage Time Spent in Each Shelter:");
        for (shelterImplementation shelter : shelters) {
            System.out.printf("Shelter %s (ID: %d): %.2f days\n", 
                shelter.getName(), 
                shelter.getId(), 
                report.avg(shelter)
            );
        }

        System.out.println("--------------------------");
    }
   
}
    
    

