import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] matriz = new int[4][4];
        boolean rellenada = false;
        int opcion;

        do {
            mostrarMenu();
            opcion = pedirEntero(sc, "Elige una opción: ");

            if (opcion >= 2 && opcion <= 6 && !rellenada) {
                System.out.println("Error: Debes rellenar la matriz primero (opción 1).");
            } else {
                rellenada = ejecutarOpcion(opcion, matriz, rellenada, sc);
            }

        } while (opcion != 7);

        sc.close();
    }

    public static void mostrarMenu() {
        System.out.println("\nMENÚ DE MATRIZ 4x4");
        System.out.println("1. Rellenar toda la matriz");
        System.out.println("2. Suma de una fila");
        System.out.println("3. Suma de una columna");
        System.out.println("4. Sumar la diagonal principal");
        System.out.println("5. Sumar la diagonal inversa");
        System.out.println("6. Media de todos los valores");
        System.out.println("7. Salir");
    }

    public static boolean ejecutarOpcion(int opcion, int[][] matriz, boolean rellenada, Scanner sc) {
        switch (opcion) {
            case 1 -> {
                rellenarMatriz(matriz, sc);
                mostrarMatriz(matriz);
                return true;
            }
            case 2 -> {
                int fila = pedirIndiceValido(sc, "fila", matriz.length);
                System.out.println("Suma de la fila " + fila + ": " + sumarFila(matriz, fila));
            }
            case 3 -> {
                int columna = pedirIndiceValido(sc, "columna", matriz[0].length);
                System.out.println("Suma de la columna " + columna + ": " + sumarColumna(matriz, columna));
            }
            case 4 -> System.out.println("Suma de la diagonal principal: " + sumarDiagonalPrincipal(matriz));
            case 5 -> System.out.println("Suma de la diagonal inversa: " + sumarDiagonalInversa(matriz));
            case 6 -> System.out.println("Media de todos los valores: " + calcularMedia(matriz));
            case 7 -> System.out.println("Saliendo del programa");
            default -> System.out.println("Opción no válida. Elige un número del 1 al 7.");
        }
        return rellenada;
    }

    public static int pedirEntero(Scanner sc, String mensaje) {
        int numero = 0;
        boolean valido = false;

        while (!valido) {
            try {
                System.out.print(mensaje);
                numero = sc.nextInt();
                valido = true;
            } catch (InputMismatchException e) {
                System.out.println("Error: Debes introducir un número entero.");
                sc.nextLine();
            }
        }
        return numero;
    }

    public static int pedirIndiceValido(Scanner sc, String tipo, int limite) {
        int indice;
        do {
            indice = pedirEntero(sc, "Elige una " + tipo + " (0 a " + (limite - 1) + "): ");
            if (indice < 0 || indice >= limite) {
                System.out.println("Error: La " + tipo + " debe estar entre 0 y " + (limite - 1) + ".");
            }
        } while (indice < 0 || indice >= limite);
        return indice;
    }

    public static void rellenarMatriz(int[][] matriz, Scanner sc) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                matriz[i][j] = pedirEntero(sc, "Valor para [" + i + "][" + j + "]: ");
            }
        }
        System.out.println("Matriz rellenada correctamente.");
    }

    public static void mostrarMatriz(int[][] matriz) {
        System.out.println("\nMatriz actual:");
        for (int[] fila : matriz) {
            for (int valor : fila) {
                System.out.print(valor + "\t");
            }
            System.out.println();
        }
    }

    public static int sumarFila(int[][] matriz, int fila) {
        int suma = 0;
        for (int j = 0; j < matriz[fila].length; j++) {
            suma += matriz[fila][j];
        }
        return suma;
    }

    public static int sumarColumna(int[][] matriz, int columna) {
        int suma = 0;
        for (int i = 0; i < matriz.length; i++) {
            suma += matriz[i][columna];
        }
        return suma;
    }

    public static int sumarDiagonalPrincipal(int[][] matriz) {
        int suma = 0;
        for (int i = 0; i < matriz.length; i++) {
            suma += matriz[i][i];
        }
        return suma;
    }

    public static int sumarDiagonalInversa(int[][] matriz) {
        int suma = 0;
        for (int i = 0; i < matriz.length; i++) {
            suma += matriz[i][matriz.length - 1 - i];
        }
        return suma;
    }

    public static int sumarTodos(int[][] matriz) {
        int suma = 0;
        for (int i = 0; i < matriz.length; i++) {
            suma += sumarFila(matriz, i);
        }
        return suma;
    }

    public static double calcularMedia(int[][] matriz) {
        int totalElementos = matriz.length * matriz[0].length;
        return (double) sumarTodos(matriz) / totalElementos;
    }
}