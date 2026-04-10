/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.empresa;

/**
 *
 * @author GALO VILLAMAR
 */
public class Conductor {
    
    String name;
    String lastname;
    String idnumber;
    String license;
    int yearsexperience;

    public Conductor() {
    }
    
    

    public Conductor(String name, String lastname, String idnumber, String license, int yearsexperience) {
        this.name = name;
        this.lastname = lastname;
        this.idnumber = idnumber;
        this.license = license;
        this.yearsexperience = yearsexperience;
    }

    public void Mostrar(){
         System.out.println("name: " + name);
         System.out.println("lastname: " + lastname);
         System.out.println("idnumber: " + idnumber);
         System.out.println("license: " + license);
         System.out.println("yearsexperience: " + yearsexperience);
         
    }
  
}
