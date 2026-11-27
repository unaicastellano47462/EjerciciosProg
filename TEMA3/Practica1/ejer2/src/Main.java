import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Cuantos numeros quieres generar: ");
        int cantidad = sc.nextInt();

        int[] numeros = new int[cantidad];
        int suma = 0;

        for (int i = 0; i < cantidad; i++) {
            numeros[i] = (int) (Math.random() * 100);
        }

        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Posicion " + i + ": " + numeros[i]);
            suma += numeros[i];
        }

        System.out.println("La suma de todos los valores es: " + suma);

        sc.close();
    }
}