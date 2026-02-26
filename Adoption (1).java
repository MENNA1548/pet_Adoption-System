/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package loginandsignup;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 *
 * @author admin
 */
public class Adoption {
    private Adopter adopter;
    private Request adoptionRequest;
    private int adoptionID;
    private static int adoptionCounter = 0;
    public static List<Adoption> adoptions = new ArrayList<>();
    private Pet pet;
    private Boolean requestStatus = null;

public Adoption(Adopter adopter)
{   
    this.adoptionRequest = adopter.getAdopterRequest();
}    
    public void sendRequestToAdmin(Admin admin) {
        admin.managerequest(adoptionRequest, adopter);
    }
    
    public boolean receiveRequestStatus() {
        this.requestStatus = this.adoptionRequest.isStatus();
        return this.requestStatus;
    }

    public void sendRequestToAdopter(Pet pet) {
        if (requestStatus) {
            adopter.setAdoptioncount();
            /**
            Adoption newAdoption = new Adoption();
            newAdoption.adopter = this.adopter;
            newAdoption.pet = pet;
            newAdoption.requestStatus = this.requestStatus;
            newAdoption.adoptionRequest = this.adoptionRequest;
            newAdoption.adoptionID = adoptionCounter;
            adoptions.add(newAdoption);
            * */
            Adoption.adoptionCounter++;
            Date currentDate = new Date();
            AdoptionHistory adoptHistory = new AdoptionHistory(adoptionID, pet.getName(), pet.getBreed(), currentDate, requestStatus, 100);
            adopter.adoptionHistory.add(adoptHistory);
            System.out.println("Adoption successful! Pet assigned: " + pet.getName());
        } else if (requestStatus = null){
            System.out.println("Adoption request pending.");
        }
        else
            System.out.println ("Adoption request denied.");
    } 
    
    public static void displayAllAdoptions(){
        System.out.println("The total number of adoptions is: " + adoptionCounter);
        System.out.println("All Adoptions that have occured: ");
        System.out.println(adoptions);
    }
}


