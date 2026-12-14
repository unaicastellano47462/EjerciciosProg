import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class Main {

    private static Deque<String> pilaLibros = new ArrayDeque<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        String opcion;

        do {
            opcion = pedirOpcionMenu();

            switch (opcion) {
                case "a" -> anadirLibro();
                case "b" -> consultarLibroSuperior();
                case "c" -> retirarLibroSuperior();
                case "d" -> mostrarLibros();
                case "e" -> verificarPilaVacia();
                case "f" -> System.out.println("Saliendo del programa...");
                default -> System.out.println("Opción no válida. Elige una letra de la 'a' a la 'f'.");
            }
        } while (!opcion.equals("f"));

        sc.close();
    }

    private static String pedirOpcionMenu() {
        System.out.println("\n--- GESTIÓN DE PILA DE LIBROS ---");
        System.out.println("a) Añadir un libro a la pila");
        System.out.println("b) Consultar el libro en la parte superior");
        System.out.println("c) Retirar el libro en la parte superior");
        System.out.println("d) Mostrar todos los libros en la pila");
        System.out.println("e) Verificar si la pila está vacía");
        System.out.println("f) Salir del programa");
        System.out.print("Seleccione una opción: ");

        return sc.nextLine().trim().toLowerCase();
    }

    private static void anadirLibro() {
        System.out.print("Introduce el título del libro: ");
        String titulo = sc.nextLine().trim();

        if (titulo.isEmpty()) {
            System.out.println("El título no puede estar vacío.");
            return;
        }

        pilaLibros.push(titulo);
        System.out.println("Libro '" + titulo + "' añadido a la parte superior de la pila.");
    }

    private static void consultarLibroSuperior() {
        if (pilaLibros.isEmpty()) {
            System.out.println("La pila está vacía. No hay ningún libro para consultar.");
        } else {
            System.out.println("Libro en la parte superior: " + pilaLibros.peek());
        }
    }

    private static void retirarLibroSuperior() {
        if (pilaLibros.isEmpty()) {
            System.out.println("La pila está vacía. No hay ningún libro para retirar.");
        } else {
            String libroRetirado = pilaLibros.pop();
            System.out.println("Se ha retirado el libro: " + libroRetirado);
        }
    }

    private static void mostrarLibros() {
        if (pilaLibros.isEmpty()) {
            System.out.println("La pila está vacía.");
            return;
        }

        System.out.println("\nLibros en la pila (del más reciente al más antiguo):");
        for (String libro : pilaLibros) {
            System.out.println("- " + libro);
        }
    }

    private static void verificarPilaVacia() {
        if (pilaLibros.isEmpty()) {
            System.out.println("La pila está vacía.");
        } else {
            System.out.println("La pila NO está vacía. Contiene " + pilaLibros.size() + " libro(s).");
        }
    }
}