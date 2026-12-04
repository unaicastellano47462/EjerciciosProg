import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Main {

    private static Set<String> porteros = new HashSet<>();
    private static Set<String> defensas = new HashSet<>();
    private static Set<String> centrocampistas = new HashSet<>();
    private static Set<String> delanteros = new HashSet<>();

    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion = 0;

        do {
            mostarMenu();

            try {
                opcion = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                opcion = 0;
            }

            switch (opcion) {
                case 1 -> gestionarAlta();
                case 2 -> gestionarBaja();
                case 3 -> gestionarModificacion();
                case 4 -> mostrarJugadores();
                case 5 -> System.out.println("Saliendo del programa");
                default -> System.out.println("Opción no válida. Introduce un número del 1 al 5.");
            }
        } while (opcion != 5);

        sc.close();
    }

    private static void mostarMenu() {
        System.out.println("\n--- MERCADO DE INVIERNO ---");
        System.out.println("1. Alta");
        System.out.println("2. Baja");
        System.out.println("3. Modificar");
        System.out.println("4. Ver mercado");
        System.out.println("5. Salir");
        System.out.print("Seleccione una opción: ");
    }

    private static Set<String> seleccionarRol() {
        System.out.println("\nSeleccione el rol del jugador:");
        System.out.println("1. Porteros");
        System.out.println("2. Defensas");
        System.out.println("3. Centrocampistas");
        System.out.println("4. Delanteros");
        System.out.print("Opción: ");

        int seleccion;
        try {
            seleccion = Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            seleccion = 0;
        }

        return switch (seleccion) {
            case 1 -> porteros;
            case 2 -> defensas;
            case 3 -> centrocampistas;
            case 4 -> delanteros;
            default -> {
                System.out.println("Rol no válido.");
                yield null;
            }
        };
    }

    private static void gestionarAlta() {
        Set<String> conjunto = seleccionarRol();
        if (conjunto == null) return;

        System.out.print("Introduce el nombre del jugador a dar de alta: ");
        String nombre = sc.nextLine().trim();
        if (nombre.isEmpty()) return;

        if (conjunto.add(nombre)) {
            System.out.println("Jugador '" + nombre + "' añadido correctamente.");
        } else {
            System.out.println("Aviso: El jugador '" + nombre + "' ya existe en este rol.");
        }
    }

    private static void gestionarBaja() {
        Set<String> conjunto = seleccionarRol();
        if (conjunto == null) return;

        System.out.print("Introduce el nombre del jugador a dar de baja: ");
        String nombre = sc.nextLine().trim();
        if (nombre.isEmpty()) return;

        if (conjunto.remove(nombre)) {
            System.out.println("Jugador '" + nombre + "' eliminado correctamente.");
        } else {
            System.out.println("Error: No se ha encontrado al jugador '" + nombre + "' en este rol.");
        }
    }

    private static void gestionarModificacion() {
        Set<String> conjunto = seleccionarRol();
        if (conjunto == null) return;

        System.out.print("Introduce el nombre del jugador que deseas modificar: ");
        String nombreAntiguo = sc.nextLine().trim();
        if (nombreAntiguo.isEmpty()) return;

        if (conjunto.contains(nombreAntiguo)) {
            System.out.print("Introduce el nuevo nombre para '" + nombreAntiguo + "': ");
            String nombreNuevo = sc.nextLine().trim();
            if (nombreNuevo.isEmpty()) return;

            if (conjunto.contains(nombreNuevo)) {
                System.out.println("Aviso: Ya existe un jugador llamado '" + nombreNuevo + "' en este rol.");
            } else {
                conjunto.remove(nombreAntiguo);
                conjunto.add(nombreNuevo);
                System.out.println("Jugador modificado: '" + nombreAntiguo + "' -> '" + nombreNuevo + "'.");
            }
        } else {
            System.out.println("Error: El jugador '" + nombreAntiguo + "' no existe en este rol.");
        }
    }

    private static void mostrarJugadores() {
        System.out.println("\nJUGADORES DISPONIBLES EN EL MERCADO:");
        System.out.println("Porteros: " + porteros);
        System.out.println("Defensas: " + defensas);
        System.out.println("Centrocampistas: " + centrocampistas);
        System.out.println("Delanteros: " + delanteros);
    }
}