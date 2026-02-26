/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package loginandsignup;


import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author admin
 */
public class Users {
    
    protected String username;
    protected String password;
    protected String role;
    ArrayList<Adopter> adopters = new ArrayList<>();
    public static Adopter currentAdopter;
    protected Admin admin;

    
    
    

    public Users() {
    }
    
   
    Scanner in = new Scanner(System.in);
    
    private static final Menu menu = new Menu();

    public Users(Admin admin) {
        this.admin= admin;
    }
    
    public Users(String username, String password, String role) {
        this.username = username;
        this.password = password;
        this.role = role;
    }
    
    
    // Modified SignUp method
    public void SignUp() {
    System.out.println("Enter username, password, and role for sign-up");
    System.out.print("Username: ");
    username = in.nextLine();
    System.out.print("Password: ");
    password = in.nextLine();
    System.out.print("Role: ");
    role = in.nextLine();

    if (userAdopterExists(username)) {
        System.out.println("User already exists. Please login.");
        menu.SignUpandLoginMenu(); // Re-invoke SignUp and Login menu to log in
    } else {
        if (role.equalsIgnoreCase("Admin")) {
            System.out.println("Admin signed up successfully!");
            menu.SignUpandLoginMenu(); // Re-invoke SignUp and Login menu to log in
        } else if (role.equalsIgnoreCase("Adopter")) {
            Adopter adopter = new Adopter(username, password, role);
            addUserAdopter(adopter);
            
            System.out.println("Adopter signed up successfully!");
            menu.SignUpandLoginMenu(); // Re-invoke SignUp and Login menu to log in
        } else {
            System.out.println("Invalid role! Please enter Admin or Adopter.");
            menu.SignUpandLoginMenu(); // If role is invalid, prompt again
        }
    }
}


    
    
  // Modified Login method
   public void Login() {
    System.out.println("Enter username, password, and role (Admin / Adopter) for login");
    System.out.print("Username: ");
    username = in.nextLine();
    System.out.print("Password: ");
    password = in.nextLine();
    System.out.print("Role: ");
    role = in.nextLine();

    if (role.equalsIgnoreCase("Admin")) {
        if (validateLogin(username, password, role)) {
            System.out.println("Login Successful for Admin");
            menu.AdminMenu(admin);
        } else {
            System.out.println("Invalid Admin login credentials.");
            menu.SignUpandLoginMenu(); // Re-prompt login/signup
        }
    } else if (role.equalsIgnoreCase("Adopter")) {
        if (validateLogin(username, password, role)) {
            System.out.println("Login Successful for Adopter");


            if (currentAdopter != null) {
                menu.AdopterMenu(); // Redirect to Adopter Menu after login
            } else {
                System.out.println("Adopter not found!");
                menu.SignUpandLoginMenu(); // Prompt to login/signup again if adopter not found
            }
             }else {
                    System.out.println("Invalid Adopter login credentials.");
                    menu.SignUpandLoginMenu(); // Re-prompt login/signup
                }
            } else {
                System.out.println("Invalid role entered.");
                menu.SignUpandLoginMenu(); // If invalid role, prompt again
            }
}



   protected boolean validateLogin(String username, String password, String role) {
    if (role.equalsIgnoreCase("admin")) {
        // Validate admin login
        return admin.username.equals(username) && admin.password.equals(password) && admin.role.equalsIgnoreCase(role);
    } else if (role.equalsIgnoreCase("adopter")) {
        // Validate adopter login
        for (Adopter adopter : adopters) {
            if (adopter.username.equals(username) &&
                adopter.password.equals(password) &&
                adopter.role.equalsIgnoreCase(role)) {
                currentAdopter = adopter; // Assign currentAdopter
                return true;
            }
        }
    }
    return false; // Return false if no match is found
}


    
    public void addUserAdopter(Adopter adopter){
        adopters.add(adopter);
    }
    
   protected boolean userAdopterExists(String username){
       for(Adopter adopter: adopters){
           if(username.equals(adopter.username))
               return true;
       }
       return false;
   }
    
    //protected void addUser(Adopter adopter){};

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public ArrayList<Adopter> getAdopters() {
        return adopters;
    }

    public void setAdopters(ArrayList<Adopter> adopters) {
        this.adopters = adopters;
    }


    
    
            

  
    
}
