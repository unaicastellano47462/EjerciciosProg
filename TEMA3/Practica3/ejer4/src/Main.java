import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {

    private static Map<String, String> contactos = new HashMap<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        cargarContactosIniciales();
        String opcion;

        do {
            opcion = pedirOpcionMenu();

            switch (opcion) {
                case "1" -> anadirNumero();
                case "2" -> borrarNumero();
                case "3" -> buscarNumero();
                case "4" -> borrarPorNombre();
                case "5" -> buscarPorNombre();
                case "6" -> System.out.println("Saliendo del programa...");
                default -> System.out.println("Opción no válida. Elige un número del 1 al 6.");
            }
        } while (!opcion.equals("6"));

        sc.close();
    }

    private static void cargarContactosIniciales() {
        contactos.put("Ana", "600111222");
        contactos.put("Luis", "611222333");
        contactos.put("Marta", "622333444");
    }

    private static String pedirOpcionMenu() {
        System.out.println("\n--- AGENDA DE CONTACTOS ---");
        System.out.println("1.- Añadir un nuevo número.");
        System.out.println("2.- Borrar un número.");
        System.out.println("3.- Buscar un número.");
        System.out.println("4.- Borrar por nombre.");
        System.out.println("5.- Buscar por nombre.");
        System.out.println("6.- Salir.");
        System.out.print("Seleccione una opción: ");

        return sc.nextLine().trim();
    }

    private static void anadirNumero() {
        System.out.print("Introduce el nombre del compañero: ");
        String nombre = sc.nextLine().trim();

        if (nombre.isEmpty()) {
            System.out.println("El nombre no puede estar vacío.");
            return;
        }

        System.out.print("Introduce el número de teléfono: ");
        String telefono = sc.nextLine().trim();

        if (telefono.isEmpty()) {
            System.out.println("El número no puede estar vacío.");
            return;
        }

        if (contactos.containsKey(nombre)) {
            System.out.println("El contacto ya existía. Se ha actualizado su teléfono.");
        } else {
            System.out.println("Contacto '" + nombre + "' añadido correctamente.");
        }
        contactos.put(nombre, telefono);
    }

    private static void borrarNumero() {
        if (contactos.isEmpty()) {
            System.out.println("La agenda está vacía.");
            return;
        }

        System.out.print("Introduce el número de teléfono a borrar: ");
        String telefono = sc.nextLine().trim();

        String nombreEncontrado = null;
        for (Map.Entry<String, String> entrada : contactos.entrySet()) {
            if (entrada.getValue().equals(telefono)) {
                nombreEncontrado = entrada.getKey();
                break;
            }
        }

        if (nombreEncontrado != null) {
            contactos.remove(nombreEncontrado);
            System.out.println("Se ha borrado el número " + telefono + " (pertenecía a " + nombreEncontrado + ").");
        } else {
            System.out.println("No se ha encontrado ningún contacto con ese número.");
        }
    }

    private static void buscarNumero() {
        if (contactos.isEmpty()) {
            System.out.println("La agenda está vacía.");
            return;
        }

        System.out.print("Introduce el número de teléfono a buscar: ");
        String telefono = sc.nextLine().trim();

        boolean encontrado = false;
        for (Map.Entry<String, String> entrada : contactos.entrySet()) {
            if (entrada.getValue().equals(telefono)) {
                System.out.println("El número " + telefono + " pertenece a: " + entrada.getKey());
                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("No existe ningún contacto con ese número.");
        }
    }

    private static void borrarPorNombre() {
        if (contactos.isEmpty()) {
            System.out.println("La agenda está vacía.");
            return;
        }

        System.out.print("Introduce el nombre del contacto a borrar: ");
        String nombre = sc.nextLine().trim();

        String telefonoEliminado = contactos.remove(nombre);
        if (telefonoEliminado != null) {
            System.out.println("Contacto '" + nombre + "' (Tel: " + telefonoEliminado + ") eliminado.");
        } else {
            System.out.println("No se ha encontrado ningún contacto con el nombre '" + nombre + "'.");
        }
    }

    private static void buscarPorNombre() {
        if (contactos.isEmpty()) {
            System.out.println("La agenda está vacía.");
            return;
        }

        System.out.print("Introduce el nombre del contacto a buscar: ");
        String nombre = sc.nextLine().trim();

        if (contactos.containsKey(nombre)) {
            System.out.println("Teléfono de " + nombre + ": " + contactos.get(nombre));
        } else {
            System.out.println("No se ha encontrado ningún contacto con el nombre '" + nombre + "'.");
        }
    }
}