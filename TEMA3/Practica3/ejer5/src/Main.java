import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Scanner;

public class Main {

    private static final String[] ESPECIES_ACEPTADAS = {"Perro", "Gato", "Conejo", "Loro", "Tortuga"};
    private static List<String> animalesRescatados = new ArrayList<>();
    private static Map<String, String> cuidadores = new HashMap<>();
    private static Queue<String> colaAdopcion = new ArrayDeque<>();

    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        String opcion;

        do {
            opcion = pedirOpcionMenu();

            switch (opcion) {
                case "a" -> verEspeciesAceptadas();
                case "b" -> agregarAnimalRescatado();
                case "c" -> asignarCuidador();
                case "d" -> pasarAColaAdopcion();
                case "e" -> adoptarAnimal();
                case "f" -> listarAnimalesYCuidadores();
                case "g" -> System.out.println("Saliendo del programa...");
                default -> System.out.println("Opción no válida. Elige una letra de la 'a' a la 'g'.");
            }
        } while (!opcion.equals("g"));

        sc.close();
    }

    private static String pedirOpcionMenu() {
        System.out.println("\n--- GESTIÓN DEL REFUGIO DE ANIMALES ---");
        System.out.println("a) Ver especies aceptadas");
        System.out.println("b) Agregar un nuevo animal al listado de rescatados");
        System.out.println("c) Asignar un cuidador a un animal");
        System.out.println("d) Pasar un animal a la cola de espera de adopción");
        System.out.println("e) Adoptar un animal");
        System.out.println("f) Listar todos los animales y sus cuidadores actuales");
        System.out.println("g) Salir");
        System.out.print("Seleccione una opción: ");

        return sc.nextLine().trim().toLowerCase();
    }

    private static void verEspeciesAceptadas() {
        System.out.println("\nEspecies aceptadas en el refugio:");
        for (String especie : ESPECIES_ACEPTADAS) {
            System.out.println("- " + especie);
        }
    }

    private static void agregarAnimalRescatado() {
        System.out.print("Introduce el nombre del animal: ");
        String nombre = sc.nextLine().trim();

        if (nombre.isEmpty()) {
            System.out.println("El nombre no puede estar vacío.");
            return;
        }

        System.out.print("Introduce la especie (Perro, Gato, Conejo, Loro, Tortuga): ");
        String especieIntroducida = sc.nextLine().trim();

        String especieValida = validarEspecie(especieIntroducida);
        if (especieValida == null) {
            System.out.println("Lo sentimos, el refugio no acepta la especie '" + especieIntroducida + "'.");
            return;
        }

        String registro = nombre + "-" + especieValida;
        animalesRescatados.add(registro);
        System.out.println("Animal '" + registro + "' añadido al listado de rescatados.");
    }

    private static void asignarCuidador() {
        if (animalesRescatados.isEmpty() && colaAdopcion.isEmpty()) {
            System.out.println("No hay animales registrados en el refugio.");
            return;
        }

        System.out.print("Introduce el nombre del animal: ");
        String nombreAnimal = sc.nextLine().trim();

        if (!existeAnimalEnRefugio(nombreAnimal)) {
            System.out.println("No se ha encontrado ningún animal llamado '" + nombreAnimal + "' en el refugio.");
            return;
        }

        System.out.print("Introduce el nombre del cuidador/a: ");
        String nombreCuidador = sc.nextLine().trim();

        if (nombreCuidador.isEmpty()) {
            System.out.println("El nombre del cuidador no puede estar vacío.");
            return;
        }

        cuidadores.put(nombreAnimal, nombreCuidador);
        System.out.println("Se ha asignado a " + nombreCuidador + " como cuidador/a de " + nombreAnimal + ".");
    }

    private static void pasarAColaAdopcion() {
        if (animalesRescatados.isEmpty()) {
            System.out.println("No hay animales en la lista de rescatados.");
            return;
        }

        System.out.print("Introduce el nombre del animal listo para adopción: ");
        String nombreBuscado = sc.nextLine().trim();

        String animalEncontrado = null;
        for (String registro : animalesRescatados) {
            String nombre = extraerNombre(registro);
            if (nombre.equalsIgnoreCase(nombreBuscado)) {
                animalEncontrado = registro;
                break;
            }
        }

        if (animalEncontrado != null) {
            animalesRescatados.remove(animalEncontrado);
            colaAdopcion.offer(animalEncontrado);
            System.out.println("'" + animalEncontrado + "' ha pasado a la cola de espera de adopción.");
        } else {
            System.out.println("No se ha encontrado a '" + nombreBuscado + "' en la lista de rescatados.");
        }
    }

    private static void adoptarAnimal() {
        if (colaAdopcion.isEmpty()) {
            System.out.println("La cola de adopción está vacía. No hay animales esperando adopción.");
            return;
        }

        String animalAdoptado = colaAdopcion.poll();
        String nombre = extraerNombre(animalAdoptado);
        cuidadores.remove(nombre);

        System.out.println("¡Enhorabuena! El animal '" + animalAdoptado + "' ha sido adoptado.");
    }

    private static void listarAnimalesYCuidadores() {
        if (animalesRescatados.isEmpty() && colaAdopcion.isEmpty()) {
            System.out.println("No hay animales actualmente en el refugio.");
            return;
        }

        System.out.println("\n--- ANIMALES RESCATADOS ---");
        if (animalesRescatados.isEmpty()) {
            System.out.println("(Ninguno)");
        } else {
            for (String registro : animalesRescatados) {
                String nombre = extraerNombre(registro);
                String cuidador = cuidadores.getOrDefault(nombre, "Sin cuidador asignado");
                System.out.println("- " + registro + " | Cuidador/a: " + cuidador);
            }
        }

        System.out.println("\n--- EN COLA DE ADOPCIÓN ---");
        if (colaAdopcion.isEmpty()) {
            System.out.println("(Ninguno)");
        } else {
            for (String registro : colaAdopcion) {
                String nombre = extraerNombre(registro);
                String cuidador = cuidadores.getOrDefault(nombre, "Sin cuidador asignado");
                System.out.println("- " + registro + " | Cuidador/a: " + cuidador);
            }
        }
    }

    private static String validarEspecie(String especie) {
        for (String aceptada : ESPECIES_ACEPTADAS) {
            if (aceptada.equalsIgnoreCase(especie)) {
                return aceptada;
            }
        }
        return null;
    }

    private static String extraerNombre(String registro) {
        return registro.split("-")[0];
    }

    private static boolean existeAnimalEnRefugio(String nombreBuscado) {
        for (String registro : animalesRescatados) {
            if (extraerNombre(registro).equalsIgnoreCase(nombreBuscado)) {
                return true;
            }
        }
        for (String registro : colaAdopcion) {
            if (extraerNombre(registro).equalsIgnoreCase(nombreBuscado)) {
                return true;
            }
        }
        return false;
    }
}