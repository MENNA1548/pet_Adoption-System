/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package loginandsignup;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author admin
 */
public class FileManager {
   
    
    // Method to read data from a file
    public static void readFromFile(
            String fileName,
            List<Adopter> adopters,
            List<shelterImplementation> shelters
    ) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            shelterImplementation currentShelter = null;

            while ((line = reader.readLine()) != null) {
                // Parse Adopter data
                if (line.startsWith("Adopters:")) {
                    while ((line = reader.readLine()) != null && !line.isBlank()) {
                        String[] parts = line.split(", ");
                        String username = getValueFromString(parts[0]);
                        String password = getValueFromString(parts[1]);
                        String role = getValueFromString(parts[2]);
                        int id = Integer.parseInt(getValueFromString(parts[3]));
                        String name = getValueFromString(parts[4]);
                        String location = getValueFromString(parts[5]);
                        int age = Integer.parseInt(getValueFromString(parts[6]));

                        Adopter adopter = new Adopter(username, password, role, id, name, location, age, null, new ArrayList<>());
                        adopters.add(adopter);
                    }
                } 
                // Parse Shelter data
                else if (line.startsWith("Shelter Name:")) {
                    String name = getValueFromString(line);
                    currentShelter = new shelterImplementation(0, name, "", "", "");
                    shelters.add(currentShelter);
                } 
                // Parse Pets for the shelter
                else if (line.startsWith("Pet ID:") && currentShelter != null) {
                    String[] petDetails = line.split(", ");
                    int id = Integer.parseInt(getValueFromString(petDetails[0]));
                    String name = getValueFromString(petDetails[1]);
                    String species = getValueFromString(petDetails[2]);

                    Pet pet = new Pet(null, id, name, species, "", 0, "", true, null);
                    currentShelter.getPets().add(pet);
                }
                // Parse Shelter attributes in CSV format
                else if (line.startsWith("Shelters:")) {
                    continue;  // Skip or handle if needed
                }
            }
        }
    }

    // Helper method to extract value from a string (after the ": ")
    private static String getValueFromString(String str) {
        return str.split(": ")[1];
    }

    // Method to write data to a file
    public static void writeToFile(
            String fileName,
            List<Adopter> adopters,
            List<shelterImplementation> shelters
    ) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            // Writing Adopters data
            writer.write("Adopters:");
            writer.newLine();
            for (Adopter adopter : adopters) {
                writer.write("Username: " + adopter.getUsername() + ", Password: " + adopter.getPassword() +
                             ", Role: " + adopter.getRole() + ", ID: " + adopter.getID() + ", Name: " +
                             adopter.getName() + ", Location: " + adopter.getLocation() + ", Age: " + adopter.getAge());
                writer.newLine();
            }
            writer.newLine();

            // Writing Shelter and Pet data
            for (shelterImplementation shelter : shelters) {
                writer.write("Shelter Name: " + shelter.getName());
                writer.newLine();
                for (Pet pet : shelter.getPets()) {
                    writer.write("Pet ID: " + pet.getId() + ", Name: " + pet.getName() + ", Species: " + pet.getSpecies());
                    writer.newLine();
                }
                writer.newLine();
            }

            // Writing Shelter details in CSV format
            for (shelterImplementation shelter : shelters) {
                writer.write(shelter.getId() + "," +
                             shelter.getName() + "," +
                             shelter.getE_mail() + "," +
                             shelter.getPhoneNumber() + "," +
                             shelter.getLocation());
                writer.newLine(); // Add a new line for the next shelter
            }
        }
    }
    
   
   
        
        
/**        // Method to read data from a file
public static void readFromFile(
            String fileName,
            List<Adopter> adopters,
            List<shelterImplementation> shelters
        ) throws IOException {
            try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
                String line;
                shelterImplementation currentShelter = null;

                while ((line = reader.readLine()) != null) {
                    if (line.startsWith("Adopters:")) {
                        while ((line = reader.readLine()) != null && !line.isBlank()) {
                            String[] parts = line.split(", ");
                            String username = parts[0].split(": ")[1];
                            String password = parts[1].split(": ")[1];
                            String role = parts[2].split(": ")[1];
                            int id = Integer.parseInt(parts[3].split(": ")[1]);
                            String name = parts[4].split(": ")[1];
                            String location = parts[5].split(": ")[1];
                            int age = Integer.parseInt(parts[6].split(": ")[1]);
                            adopters.add(new Adopter(username, password, role, id, name, location, age, null, new ArrayList<>()));
                        }
                    } else if (line.startsWith("Shelter Name:")) {
                        String[] parts = line.split(": ");
                        currentShelter = new shelterImplementation(0, parts[1], "", "", "");
                        shelters.add(currentShelter);
                    } else if (line.startsWith("Pet ID:") && currentShelter != null) {
                        String[] petDetails = line.split(", ");
                        int id = Integer.parseInt(petDetails[0].split(": ")[1]);
                        String name = petDetails[1].split(": ")[1];
                        String species = petDetails[2].split(": ")[1];
                        Pet pet = new Pet(null, id, name, species, "", 0, "", true, null);
                        currentShelter.getPets().add(pet);
                    } else if (line.startsWith("Shelters:")) {
                        // Continue parsing shelter attributes
                        String[] attributes = line.split(",");
                        if (attributes.length == 5) { // Ensure all attributes are present
                            int id = Integer.parseInt(attributes[0]);
                            String name = attributes[1];
                            String email = attributes[2];
                            String phoneNumber = attributes[3];
                            String location = attributes[4];
                            shelterImplementation shelter = new shelterImplementation(id, name, email, phoneNumber, location);
                            shelters.add(shelter);
                        }
                    }
                }
            }
        }

        // Method to write data to a file
        public static void writeToFile(
            String fileName,
            List<Adopter> adopters,
            List<shelterImplementation> shelters
        ) throws IOException {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
                // Writing Adopters data
                writer.write("Adopters:");
                writer.newLine();
                for (Adopter adopter : adopters) {
                    writer.write("Username: " + adopter.getUsername() + ", Password: " + adopter.getPassword() + ", Role: " + adopter.getRole()
                            + ", ID: " + adopter.getID() + ", Name: " + adopter.getName() + ", Location: " + adopter.getLocation() + ", Age: " + adopter.getAge());
                    writer.newLine();
                }
                writer.newLine();

                // Writing Shelter and Pet data
                for (shelterImplementation shelter : shelters) {
                    writer.write("Shelter Name: " + shelter.getName());
                    writer.newLine();
                    for (Pet pet : shelter.getPets()) {
                        writer.write("Pet ID: " + pet.getId() + ", Name: " + pet.getName() + ", Species: " + pet.getSpecies());
                        writer.newLine();
                    }
                    writer.newLine();
                }

                // Writing Shelter details in CSV format
                for (shelterImplementation shelter : shelters) {
                    writer.write(shelter.getId() + "," +
                                 shelter.getName() + "," +
                                 shelter.getE_mail() + "," +
                                 shelter.getPhoneNumber() + "," +
                                 shelter.getLocation());
                    writer.newLine(); // Add a new line for the next shelter
                }
            }
        }
**/
    }

   



    

