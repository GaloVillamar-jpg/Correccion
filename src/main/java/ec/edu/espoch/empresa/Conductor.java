package ec.edu.espoch.empresa;

/**
 *
 * @author GALO VILLAMAR and RONNY GREFA
 */

public class Conductor {

    public String name;
    public String lastname;
    public String idnumber;
    public String license;
    public int yearsexperience;

    public Conductor() {
    }

    public Conductor(String name, String lastname, String idnumber, String license, int yearsexperience) {
        this.name = name;
        this.lastname = lastname;
        this.idnumber = idnumber;
        this.license = license;
        this.yearsexperience = yearsexperience;
    }

    public void mostrar() {
        System.out.println("Nombre: " + name);
        System.out.println("Apellido: " + lastname);
        System.out.println("Cédula: " + idnumber);
        System.out.println("Licencia: " + license);
        System.out.println("Experiencia: " + yearsexperience + " años");
    }
}