/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.empresa;

/**
 *
 * @author GALO VILLAMAR
 */
public class Auto {
    
    String platelicense;
    String brand;
    int capacitymax;
    int baterylevel;

    public Auto() {
    }
    
    

    public Auto(String platelicense, String brand, int capacityMax, int baterylevel) {
        this.platelicense = platelicense;
        this.brand = brand;
        this.capacitymax = capacityMax;
        this.baterylevel = baterylevel;
    }
    
    public void Imprimir(){
         System.out.println("platelicense: " + platelicense);
         System.out.println("brand: " + brand);
         System.out.println("capacitymax: " + capacitymax);
         System.out.println("baterylevel: " + baterylevel);
    }
    
}
