package ec.edu.espoch.empresa;

public class Route {

    public String date;
    public double distanceTraveled;
    public int numberPackages;
    public double timeEstimated;

    // RELACIÓN
    public Conductor conductor;
    public Auto auto;

    public Route() {
    }

    public Route(String date, double distanceTraveled, int numberPackages, double timeEstimated, Conductor conductor, Auto auto) {
        this.date = date;
        this.distanceTraveled = distanceTraveled;
        this.numberPackages = numberPackages;
        this.timeEstimated = timeEstimated;
        this.conductor = conductor;
        this.auto = auto;
    }

    public void mostrar() {
        System.out.println("\n=== DATOS DE RUTA ===");
        System.out.println("Fecha: " + date);
        System.out.println("Distancia: " + distanceTraveled + " km");
        System.out.println("Paquetes: " + numberPackages);
        System.out.println("Tiempo: " + timeEstimated + " h");

        System.out.println("\n--- Conductor ---");
        conductor.mostrar();

        System.out.println("\n--- Vehículo ---");
        auto.imprimir();
    }

    public double velocidadPromedio() {
        return distanceTraveled / timeEstimated;
    }
}