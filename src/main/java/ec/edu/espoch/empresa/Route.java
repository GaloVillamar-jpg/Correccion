/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.empresa;

/**
 *
 * @author GALO VILLAMAR
 */
public class Route {
    
    String date;
    String distancetraveled;
    String numberpack;
    String timeestimated;

    public Route() {
    }

    public Route(String date, String distancetraveled, String numberpack, String timeestimated) {
        this.date = date;
        this.distancetraveled = distancetraveled;
        this.numberpack = numberpack;
        this.timeestimated = timeestimated;
    }

    public void MostrarIp(){
        
        System.out.println("date: " + date);
         System.out.println("distancetraveled: " + distancetraveled);
         System.out.println("numberpack: " + numberpack);
         System.out.println("timeestimated: " + timeestimated);
        
    }
    
}
