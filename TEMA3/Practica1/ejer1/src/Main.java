import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] numeros = new double[10];

        System.out.println("Introduce 10 números reales:");
        for (int i = 0; i < numeros.length; i++) {
            try {
                System.out.print("Número " + (i + 1) + ": ");
                numeros[i] = scanner.nextDouble();
            } catch (Exception e) {
                System.out.println("Error: Por favor, introduce un número válido.");
                scanner.nextLine();
                i--;
            }
        }

        salidaDeDatos(numeros);

    }

    public static void salidaDeDatos(double[] numeros) {
        Arrays.sort(numeros);

        System.out.println("El valor MÍNIMO es: " + numeros[0]);
        System.out.println("El valor MÁXIMO es: " + numeros[numeros.length - 1]);

    }
}