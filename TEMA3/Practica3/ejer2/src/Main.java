import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class Main {

    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static Scanner sc = new Scanner(System.in);

    private static Queue<LocalDate> colaFechas = new LinkedList<>();
    private static Queue<String> colaProductos = new LinkedList<>();

    public static void main(String[] args) {
        registrarProductos();
        LocalDate fechaReferencia = pedirFecha("\nIntroduce la fecha de referencia (dd/MM/yyyy): ");
        eliminarCaducados(fechaReferencia);
        mostrarProductos();
        sc.close();
    }

    private static void registrarProductos() {
        System.out.println("REGISTRO DE PRODUCTOS (0 para salir)");

        while (true) {
            System.out.print("Nombre del producto: ");
            String nombre = sc.nextLine().trim();

            if (nombre.equals("0")) {
                break;
            }

            LocalDate fecha = pedirFecha("Fecha de caducidad (dd/MM/yyyy): ");

            colaProductos.offer(nombre);
            colaFechas.offer(fecha);
        }
    }

    private static LocalDate pedirFecha(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String entrada = sc.nextLine().trim();
            try {
                return LocalDate.parse(entrada, FORMATO);
            } catch (DateTimeParseException e) {
                System.out.println("Formato incorrecto. Usa dd/MM/yyyy (ej. 25/12/2026).");
            }
        }
    }

    private static void eliminarCaducados(LocalDate fechaReferencia) {
        System.out.println("\nCOMPROBACIÓN DE CADUCIDAD");
        int totalElementos = colaFechas.size();
        int eliminados = 0;

        for (int i = 0; i < totalElementos; i++) {
            LocalDate fechaActual = colaFechas.poll();
            String productoActual = colaProductos.poll();

            if (fechaActual.isBefore(fechaReferencia)) {
                System.out.println("Eliminado por caducidad: " + productoActual + " (" + fechaActual.format(FORMATO) + ")");
                eliminados++;
            } else {
                colaFechas.offer(fechaActual);
                colaProductos.offer(productoActual);
            }
        }

        if (eliminados == 0) {
            System.out.println("No había productos caducados.");
        }
    }

    private static void mostrarProductos() {
        System.out.println("\nPRODUCTOS VIGENTES");

        if (colaProductos.isEmpty()) {
            System.out.println("No quedan productos en la cola.");
            return;
        }

        int restantes = colaProductos.size();
        for (int i = 0; i < restantes; i++) {
            String prod = colaProductos.poll();
            LocalDate fec = colaFechas.poll();

            System.out.println("- " + prod + " | Caduca el: " + fec.format(FORMATO));

            colaProductos.offer(prod);
            colaFechas.offer(fec);
        }
    }
}