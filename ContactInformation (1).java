/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package loginandsignup;

/**
 *
 * @author admin
 */
public class ContactInformation {
    
    private String phonenumber;
    private String emailaddress;
    private String address;
                
    public ContactInformation(String phonenumber, String emailaddress, String address) {
        this.phonenumber = phonenumber;
        this.emailaddress = emailaddress;
	this.address = address;		
	}
    
   public void setContactInformation(String phonenumber, String emailaddress, String address) {
        this.phonenumber = phonenumber;
        this.emailaddress = emailaddress;
	this.address = address;		
   }

    public String getPhonenumber() {
        return phonenumber;
    }

    public void setPhonenumber(String phonenumber) {
        this.phonenumber = phonenumber;
    }

   

    public String getEmailaddress() {
        return emailaddress;
    }

    public void setEmailaddress(String emailaddress) {
        this.emailaddress = emailaddress;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
   
    
		
     public void displayContactInformation(){
        System.out.println("Phone number: " + this.phonenumber);
        System.out.println("Email Address: " + this.emailaddress);
        System.out.println("Address: " + this.emailaddress);
    }
    
}
