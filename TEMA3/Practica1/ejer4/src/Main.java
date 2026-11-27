import java.util.Scanner;

public class Main {
    static String[] meses = {"enero", "febrero", "marzo", "abril", "mayo", "junio",
            "julio", "agosto", "septiembre", "octubre", "noviembre", "diciembre"};
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {

        String mesIntroducido = introducirMes();

        if (comprobarMes(mesIntroducido)) {
            System.out.println("El mes " + mesIntroducido + " es correcto.");
        } else {
            System.out.println("Error: " + mesIntroducido + " no es un mes válido.");
        }

        sc.close();
    }

    public static String introducirMes() {
        try{
        System.out.print("Introduce un mes: ");
        return sc.nextLine();
        } catch (Exception e) {
            System.out.println("Error al introducir el mes: " + e.getMessage());
            return "";
        }
    }

    public static boolean comprobarMes(String mes) {
        for (String m : meses) {
            if (m.equalsIgnoreCase(mes)) {
                return true;
            }
        }
        return false;
    }
}