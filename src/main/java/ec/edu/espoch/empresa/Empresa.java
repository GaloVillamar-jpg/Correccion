package ec.edu.espoch.empresa;

import java.util.Scanner;

public class Empresa {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        // CONDUCTOR
        System.out.println("Ingrese nombre:");
        String name = entrada.nextLine();

        System.out.println("Ingrese apellido:");
        String lastname = entrada.nextLine();

        System.out.println("Ingrese cedula:");
        String idnumber = entrada.nextLine();

        System.out.println("Ingrese licencia:");
        String license = entrada.nextLine();

        System.out.println("Ingrese años de experiencia:");
        int years = entrada.nextInt();
        entrada.nextLine();

        Conductor con = new Conductor(name, lastname, idnumber, license, years);

        // AUTO
        System.out.println("\nIngrese placa:");
        String plate = entrada.nextLine();

        System.out.println("Ingrese marca:");
        String brand = entrada.nextLine();

        System.out.println("Ingrese capacidad maxima:");
        int capacity = entrada.nextInt();
        entrada.nextLine();

        System.out.println("Estado del vehículo (OFF / IN OPERATION):");
        String status = entrada.nextLine();

        Auto auto = new Auto(plate, brand, capacity, status);

        // Validación
        if (!auto.puedeUsarse()) {
            System.out.println("El vehículo no puede ser usado.");
            return;
        }

        // RUTA
        System.out.println("\nIngrese fecha:");
        String date = entrada.nextLine();

        System.out.println("Ingrese distancia recorrida:");
        double distance = entrada.nextDouble();

        System.out.println("Ingrese numero de paquetes:");
        int packages = entrada.nextInt();

        System.out.println("Ingrese tiempo estimado:");
        double time = entrada.nextDouble();

        Route ruta = new Route(date, distance, packages, time, con, auto);

        ruta.mostrar();

        // Procesos
        double velocidad = ruta.velocidadPromedio();
        System.out.println("\nVelocidad promedio: " + velocidad + " km/h");

        // Actualizar batería
        auto.consumirBateria(20);
        System.out.println("Batería después del viaje: " + auto.batteryLevel);

    }
}