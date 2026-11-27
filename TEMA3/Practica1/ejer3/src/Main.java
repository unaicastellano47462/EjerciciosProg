import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    static Scanner input = new Scanner(System.in);
    static char [] letras = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J',
            'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T',
            'U', 'V', 'W', 'X', 'Y', 'Z'};

    public static void main(String[] args) {
        String resultado = procesarProcesamiento(letras);

        System.out.println("La cadena resultante es: " + resultado);
    }

    public static String procesarProcesamiento(char[] arrayLetras) {
        String cadena = "";
        int posicion = 0;

        do {
            try {
                posicion = pedirPosicion();

                cadena = validarPosicion(posicion, arrayLetras, cadena);
            } catch (InputMismatchException e) {
                System.out.println("Entrada no valida. Ingrese un numero.");
                input.nextLine();
                posicion = 0;
            }
        } while (posicion != -1);

        return cadena;
    }

    public static int pedirPosicion() {
        System.out.println("Ingrese una posicion: ");
        return input.nextInt();
    }

    public static String validarPosicion(int posicion, char[] arrayLetras, String cadena) {
        if (posicion >= 0 && posicion < arrayLetras.length) {
            cadena += arrayLetras[posicion];
        } else if (posicion != -1) {
            System.out.println("Posicion fuera de rango");
        }
        return cadena;
    }
}