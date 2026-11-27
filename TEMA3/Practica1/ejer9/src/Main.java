import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numCiudades = pedirEnteroPositivo(sc, "Introduce el número de ciudades: ");
        String[] ciudades = pedirCiudades(sc, numCiudades);

        int numDias = pedirEnteroPositivo(sc, "Introduce el número de días: ");
        int numHoras = pedirEnteroPositivo(sc, "Introduce el número de horas por día a registrar: ");

        double[][][] temperaturas = new double[numCiudades][numDias][numHoras];

        rellenarTemperaturas(temperaturas, ciudades, sc);
        mostrarMediasCiudades(temperaturas, ciudades);
        mostrarMediasDias(temperaturas);

        sc.close();
    }

    public static int pedirEnteroPositivo(Scanner sc, String mensaje) {
        int numero = 0;
        boolean valido = false;

        while (!valido) {
            try {
                System.out.print(mensaje);
                numero = sc.nextInt();
                sc.nextLine();
                if (numero <= 0) {
                    System.out.println("Error: El número debe ser mayor que 0.");
                } else {
                    valido = true;
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: Debes introducir un número entero.");
                sc.nextLine();
            }
        }
        return numero;
    }

    public static double pedirTemperatura(Scanner sc, String mensaje) {
        double temp = 0;
        boolean valido = false;

        while (!valido) {
            try {
                System.out.print(mensaje);
                temp = sc.nextDouble();
                valido = true;
            } catch (InputMismatchException e) {
                System.out.println("Error: Debes introducir un número válido.");
                sc.nextLine();
            }
        }
        return temp;
    }

    public static String[] pedirCiudades(Scanner sc, int numCiudades) {
        String[] ciudades = new String[numCiudades];
        System.out.println("NOMBRES DE LAS CIUDADESº");
        for (int i = 0; i < numCiudades; i++) {
            System.out.print("Nombre de la ciudad " + (i + 1) + ": ");
            ciudades[i] = sc.nextLine();
        }
        return ciudades;
    }

    public static void rellenarTemperaturas(double[][][] temperaturas, String[] ciudades, Scanner sc) {
        System.out.println("REGISTRO DE TEMPERATURAS");
        for (int c = 0; c < temperaturas.length; c++) {
            System.out.println("Ciudad: " + ciudades[c]);
            for (int d = 0; d < temperaturas[c].length; d++) {
                System.out.println("  Día " + (d + 1) + ":");
                for (int h = 0; h < temperaturas[c][d].length; h++) {
                    temperaturas[c][d][h] = pedirTemperatura(sc, "    Hora " + (h + 1) + " (°C): ");
                }
            }
        }
    }

    public static double calcularMediaCiudad(double[][][] temperaturas, int ciudad) {
        double suma = 0;
        int totalMediciones = temperaturas[ciudad].length * temperaturas[ciudad][0].length;

        for (int d = 0; d < temperaturas[ciudad].length; d++) {
            for (int h = 0; h < temperaturas[ciudad][d].length; h++) {
                suma += temperaturas[ciudad][d][h];
            }
        }
        return suma / totalMediciones;
    }

    public static void mostrarMediasCiudades(double[][][] temperaturas, String[] ciudades) {
        System.out.println("TEMPERATURA MEDIA POR CIUDAD");
        for (int c = 0; c < ciudades.length; c++) {
            System.out.printf("%s: %.2f °C%n", ciudades[c], calcularMediaCiudad(temperaturas, c));
        }
    }

    public static double calcularMediaDia(double[][][] temperaturas, int dia) {
        double suma = 0;
        int totalMediciones = temperaturas.length * temperaturas[0][dia].length;

        for (int c = 0; c < temperaturas.length; c++) {
            for (int h = 0; h < temperaturas[c][dia].length; h++) {
                suma += temperaturas[c][dia][h];
            }
        }
        return suma / totalMediciones;
    }

    public static void mostrarMediasDias(double[][][] temperaturas) {
        System.out.println("TEMPERATURA MEDIA POR DÍA");
        int numDias = temperaturas[0].length;
        for (int d = 0; d < numDias; d++) {
            System.out.printf("Día %d: %.2f °C%n", (d + 1), calcularMediaDia(temperaturas, d));
        }
    }
}