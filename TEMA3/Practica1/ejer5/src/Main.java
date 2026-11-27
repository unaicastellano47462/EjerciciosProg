import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);

    static String[] letras = {"A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z"};

    static int[] contadores = new int[26];

    public static void main(String[] args) {
        introducirTexto();
    }

    public static void introducirTexto() {
        try {
            System.out.println("Introduce un texto: ");
            String texto = sc.nextLine();

            contarLetras(texto);

        } catch (Exception e) {
            System.out.println("Error al introducir el texto: " + e.getMessage());
        }
    }

    public static void contarLetras(String texto) {
        texto = texto.toUpperCase();

        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);

            if (c >= 'A' && c <= 'Z') {
                int indice = c - 'A';

                contadores[indice]++;
            }
        }

        mostrarResultados();
    }

    public static void mostrarResultados() {
        System.out.println("\nResultados del recuento:");

        for (int i = 0; i < letras.length; i++) {
            if (contadores[i] > 0) {
                System.out.println(letras[i] + " " +  contadores[i]);
            }
        }
    }
}