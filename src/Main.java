import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Sismos sismos = new Sismos();

        try {
            sismos.agregarSismo("ATACAMA", "IQUIQUE", 5.2f);
            sismos.agregarSismo("ARICA", "PARINACOTA", 3.8f);
        } catch (SismoInvalidoException e) {
            System.out.println("Excepcion: " + e.getMessage());
        }

        System.out.println(" ");

        try {
            sismos.agregarSismo("", "LIMACHE", 4.5f);
        } catch (SismoInvalidoException e) {
            System.out.println("Excepcion: " + e.getMessage());
        }

        System.out.println(" ");

        try {
            sismos.agregarSismo("MAGALLANES", null, 3.2f);
        } catch (SismoInvalidoException e) {
            System.out.println("Excepcion capturada: " + e.getMessage());
        }

        System.out.println(" ");

        System.out.println("ingrese el numero de magnitud");
        String xd = sc.next();

        try {
            sismos.agregarSismo("Región del Biobío", "Concepción", xd);
        } catch (SismoInvalidoException e) {
            System.out.println("Excepcion capturada: " + e.getMessage());
        }
    }
}