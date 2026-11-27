import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Main {

    private static ArrayList<Double> lista = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        llenarLista();
        mostrarMenu();
    }

    public static void llenarLista() {
        String entrada;
        do {
            System.out.println("Inserta un número o 'menu': ");
            entrada = sc.nextLine().trim();

            if (!entrada.equalsIgnoreCase("menu")) {
                try {
                    double numero = Double.parseDouble(entrada.replace(",", "."));
                    lista.add(numero);
                } catch (NumberFormatException e) {
                    System.out.println("Error: introduce un número real válido o 'menu'.");
                }
            }
        } while (!entrada.equalsIgnoreCase("menu"));
    }

    public static void mostrarMenu() {
        int opcion = -1;

        do {
            System.out.println("\n--- MENÚ DE OPERACIONES ---");
            System.out.println("1) Visualizar el valor máximo y el mínimo");
            System.out.println("2) Buscar un número");
            System.out.println("3) Buscar y borrar un número");
            System.out.println("4) Convertir el ArrayList en un array");
            System.out.println("5) Mostrar número de elementos (si no está vacío)");
            System.out.println("6) Insertar un nuevo elemento por el final");
            System.out.println("7) Insertar un nuevo elemento en una posición concreta");
            System.out.println("8) Borrar un elemento de una posición concreta");
            System.out.println("9) Calcular la suma y la media aritmética");
            System.out.println("0) Finalizar");
            System.out.print("Elige una opción (0-9): ");

            try {
                opcion = Integer.parseInt(sc.nextLine().trim());

                switch (opcion) {
                    case 1 -> mostrarMaxMin();
                    case 2 -> buscarNumero();
                    case 3 -> buscarYBorrar();
                    /*case 4 -> convertirAArray();
                    case 5 -> mostrarCantidadElementos();
                    case 6 -> insertarAlFinal();
                    case 7 -> insertarEnPosicion();
                    case 8 -> borrarEnPosicion();
                    case 9 -> calcularSumaYMedia();*/
                    case 0 -> System.out.println("Programa finalizado.");
                    default -> System.out.println("Error: elige un número entre 0 y 9.");
                }
            } catch (NumberFormatException e) {
                opcion = -1;
                System.out.println("Error: debes introducir un número entre 0 y 9.");
            }
        } while (opcion != 0);
    }


    public static void mostrarMaxMin() {
        if (lista.isEmpty()) {
            System.out.println("La lista está vacía.");
        } else {
            double max = lista.stream().max((a, b) -> a.compareTo(b)).get();
            double min = lista.stream().min((a, b) -> a.compareTo(b)).get();
            System.out.println("\nValor máximo: " + max);
            System.out.println("Valor mínimo: " + min);
        }
    }

    public static void buscarNumero() {
        if (lista.isEmpty()) {
            System.out.println("La lista está vacía.");
            return;
        }

        System.out.print("Introduce el número a buscar: ");
        String entrada = sc.nextLine().trim();
        try {
            double numero = Double.parseDouble(entrada.replace(",", "."));
            if (lista.contains(numero)) {
                System.out.println("El número " + numero + " se encuentra en la lista.");
            } else {
                System.out.println("El número " + numero + " no se encuentra en la lista.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: introduce un número real válido.");
        }
    }

    public static void buscarYBorrar() {
        if (lista.isEmpty()) {
            System.out.println("La lista está vacía.");
            return;
        }

        System.out.print("Introduce el número a buscar y borrar: ");
        String entrada = sc.nextLine().trim();
        try {
            double numero = Double.parseDouble(entrada.replace(",", "."));
            if (lista.contains(numero)) {
                lista.remove(numero);
                System.out.println("El número " + numero + " ha sido borrado de la lista.");
            } else {
                System.out.println("El número " + numero + " no se encuentra en la lista.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: introduce un número real válido.");
        }
    }
}