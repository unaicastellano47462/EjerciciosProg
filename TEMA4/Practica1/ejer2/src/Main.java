import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {

    private static Map<Integer, Alumno> agenda = new HashMap<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        anadirAlumnos();
        visualizarAlumnosPorCodigo();

        sc.close();
    }

    private static void anadirAlumnos() {
        System.out.println("ALTA DE ALUMNOS EN LA AGENDA");

        while (true) {
            Integer codigo = pedirCodigoOFin("\nIntroduce el código del alumno: ");

            if (codigo == null) {
                break;
            }

            if (codigo < 0) {
                System.out.println("El código debe ser un número positivo.");
                continue;
            }

            System.out.print("Introduce el nombre: ");
            String nombre = sc.nextLine().trim();

            System.out.print("Introduce el domicilio: ");
            String domicilio = sc.nextLine().trim();

            Integer telefono = pedirTelefono();

            Alumno alumno = new Alumno(codigo, nombre, domicilio, telefono);
            agenda.put(codigo, alumno);
            System.out.println("Alumno '" + nombre + "' guardado correctamente.");
        }
    }

    private static void visualizarAlumnosPorCodigo() {
        if (agenda.isEmpty()) {
            System.out.println("\nNo se ha registrado ningún alumno en la agenda.");
            return;
        }

        System.out.println("\nCONSULTA DE ALUMNOS");

        while (true) {
            Integer codigoBuscado = pedirCodigoOFin("\nIntroduce el código del alumno que deseas visualizar: ");

            if (codigoBuscado == null) {
                System.out.println("Saliendo del programa...");
                break;
            }

            Alumno alumno = agenda.get(codigoBuscado);

            if (alumno != null) {
                System.out.println("\n" + alumno);
            } else {
                System.out.println("No existe ningún alumno con el código " + codigoBuscado + ".");
            }
        }
    }

    private static Integer pedirCodigoOFin(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String entrada = sc.nextLine().trim();

            if (entrada.equalsIgnoreCase("fin")) {
                return null;
            }

            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Error: introduce un número entero válido o 'fin' para terminar.");
            }
        }
    }

    private static Integer pedirTelefono() {
        Pattern patron = Pattern.compile("^[0-9]{9}$");

        while (true) {
            System.out.print("Introduce el teléfono (9 dígitos): ");
            String entrada = sc.nextLine().trim();
            Matcher mat = patron.matcher(entrada);

            if (mat.matches()) {
                return Integer.parseInt(entrada);
            } else {
                System.out.println("Error: el teléfono debe tener exactamente 9 dígitos numéricos.");
            }
        }
    }
}