import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {

    private static List<Persona> listaPersonas = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        introducirPersonas();

        if (listaPersonas.isEmpty()) {
            System.out.println("\nNo se ha registrado ninguna persona.");
        } else {
            mostrarMayorEdad();
            mostrarPersonasElche();
            mostrarTotalMayoresDeEdad();
        }

        sc.close();
    }

    private static void introducirPersonas() {
        System.out.println("--- REGISTRO DE PERSONAS ---");

        while (true) {
            String nombre = pedirTextoLogico("\nIntroduce el nombre ('fin' para terminar): ", true);
            if (nombre == null) {
                break;
            }

            Integer[] fecha = pedirFechaNacimientoLogica();
            Integer dia = fecha[0];
            Integer mes = fecha[1];
            Integer anio = fecha[2];

            String direccion = pedirTextoLogico("Introduce la dirección: ", false);
            String codigoPostal = pedirCodigoPostalLogico();
            String ciudad = pedirTextoLogico("Introduce la ciudad: ", false);

            Persona persona = new Persona(nombre, dia, mes, anio, direccion, codigoPostal, ciudad);
            listaPersonas.add(persona);
            System.out.println("Persona '" + nombre + "' registrada correctamente.");
        }
    }

    private static void mostrarMayorEdad() {
        LocalDate fechaMasAntigua = listaPersonas.get(0).getFechaNacimiento();

        for (Persona p : listaPersonas) {
            if (p.getFechaNacimiento().isBefore(fechaMasAntigua)) {
                fechaMasAntigua = p.getFechaNacimiento();
            }
        }

        System.out.println("\n--- PERSONA DE MAYOR EDAD ---");
        for (Persona p : listaPersonas) {
            if (p.getFechaNacimiento().isEqual(fechaMasAntigua)) {
                System.out.println("- " + p.getNombre() + " (" + p.getEdad() + " años)");
            }
        }
    }

    private static void mostrarPersonasElche() {
        System.out.println("\n--- PERSONAS QUE VIVEN EN ELCHE ---");
        boolean hayDeElche = false;

        for (Persona p : listaPersonas) {
            if (p.getCiudad().equalsIgnoreCase("Elche")) {
                System.out.println("- " + p.getNombre());
                hayDeElche = true;
            }
        }

        if (!hayDeElche) {
            System.out.println("Ninguna persona registrada vive en Elche.");
        }
    }

    private static void mostrarTotalMayoresDeEdad() {
        int contador = 0;

        for (Persona p : listaPersonas) {
            if (p.esMayorDeEdad()) {
                contador++;
            }
        }

        System.out.println("\n--- MAYORES DE EDAD ---");
        System.out.println("Número de personas mayores de edad: " + contador);
    }

    // --- MÉTODOS DE VALIDACIÓN ---

    private static String pedirTextoLogico(String mensaje, boolean permitirFin) {
        Pattern patronLetras = Pattern.compile(".*[a-zA-ZáéíóúÁÉÍÓÚñÑüÜ].*");

        while (true) {
            System.out.print(mensaje);
            String texto = sc.nextLine().trim();

            if (permitirFin && texto.equalsIgnoreCase("fin")) {
                return null;
            }

            if (texto.isEmpty()) {
                System.out.println("Error: este campo no puede estar vacío.");
                continue;
            }

            if (!patronLetras.matcher(texto).matches()) {
                System.out.println("Error: el texto debe contener letras y tener sentido.");
                continue;
            }

            return texto;
        }
    }

    private static Integer[] pedirFechaNacimientoLogica() {
        int anioActual = LocalDate.now().getYear();

        while (true) {
            Integer dia = pedirEntero("Introduce el día de nacimiento: ");
            Integer mes = pedirEntero("Introduce el mes de nacimiento: ");
            Integer anio = pedirEntero("Introduce el año de nacimiento: ");

            if (anio < 1900 || anio > anioActual) {
                System.out.println("Error: el año debe estar comprendido entre 1900 y " + anioActual + ".");
                continue;
            }

            try {
                LocalDate fecha = LocalDate.of(anio, mes, dia);
                if (fecha.isAfter(LocalDate.now())) {
                    System.out.println("Error: la fecha de nacimiento no puede ser futura.");
                    continue;
                }
                return new Integer[]{dia, mes, anio};
            } catch (DateTimeException e) {
                System.out.println("Error: la fecha " + dia + "/" + mes + "/" + anio + " no existe en el calendario.");
            }
        }
    }

    private static String pedirCodigoPostalLogico() {
        Pattern patronCP = Pattern.compile("^[0-9]{5}$");

        while (true) {
            System.out.print("Introduce el código postal (5 dígitos): ");
            String cp = sc.nextLine().trim();
            Matcher mat = patronCP.matcher(cp);

            if (mat.matches()) {
                return cp;
            } else {
                System.out.println("Error: el código postal debe tener exactamente 5 números (ej. 03201).");
            }
        }
    }

    private static Integer pedirEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Error: introduce un número entero válido.");
            }
        }
    }
}