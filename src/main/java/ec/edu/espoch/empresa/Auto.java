package ec.edu.espoch.empresa;

public class Auto {

    public String plateLicense;
    public String brand;
    public int capacityMax;
    public int batteryLevel;
    public String status;

    public Auto() {
    }

    public Auto(String plateLicense, String brand, int capacityMax, String status) {
        this.plateLicense = plateLicense;
        this.brand = brand;
        this.capacityMax = capacityMax;
        this.status = status;
        this.batteryLevel = 100;
    }

    public void imprimir() {
        System.out.println("Placa: " + plateLicense);
        System.out.println("Marca: " + brand);
        System.out.println("Capacidad máxima: " + capacityMax);
        System.out.println("Batería: " + batteryLevel);
        System.out.println("Estado: " + status);
    }

    public boolean puedeUsarse() {
        return batteryLevel >= 70 && status.equals("IN OPERATION");
    }

    public void consumirBateria(int uso) {
        batteryLevel -= uso;
        if (batteryLevel < 0) {
            batteryLevel = 0;
        }
    }
}