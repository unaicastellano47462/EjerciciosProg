import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Main {

    private static Scanner sc = new Scanner(System.in);

    private static String[] asignaturasValidas = {"PROG", "LM", "ED", "BD", "I", "IPEI1", "DIGI", "SOS"};
    private static ArrayList<String> nombres = new ArrayList<>();
    private static ArrayList<ArrayList<String>> asignaturas = new ArrayList<>();
    private static ArrayList<ArrayList<Integer>> notas = new ArrayList<>();

    public static void main(String[] args) {
        System.out.println("GESTIÓN DE NOTAS - CURSO 141GA");
        pedirDatos();

        if (nombres.isEmpty()) {
            System.out.println("No se han introducido alumnos/as.");
        } else {
            mostrarMediaProgramacion();
            mostrarMediaPorAlumno();
        }

        sc.close();
    }
    public static void pedirDatos() {
        String nombre;
        do {
            System.out.print("\nNombre del alumno/a o (exit): ");
            nombre = sc.nextLine().trim();

            if (!nombre.equalsIgnoreCase("exit") && !nombre.isEmpty()) {
                nombres.add(nombre);

                ArrayList<String> asignaturasAlumno = new ArrayList<>();
                ArrayList<Integer> notasAlumno = new ArrayList<>();

                String asig;
                do {
                    System.out.print("  Asignatura " + Arrays.toString(asignaturasValidas) + " o (exit): ");
                    asig = sc.nextLine().trim().toUpperCase();

                    if (!asig.equals("EXIT")) {
                        if (!esAsignaturaValida(asig)) {
                            System.out.println("  Error: '" + asig + "' no es una asignatura válida.");
                        } else if (asignaturasAlumno.contains(asig)) {
                            System.out.println("  Error: " + nombre + " ya tiene nota en " + asig + ".");
                        } else {
                            int nota = pedirNota("  Nota de " + asig + " (0-10): ");
                            asignaturasAlumno.add(asig);
                            notasAlumno.add(nota);
                        }
                    }
                } while (!asig.equals("EXIT"));

                asignaturas.add(asignaturasAlumno);
                notas.add(notasAlumno);
            }
        } while (!nombre.equalsIgnoreCase("exit"));
    }

    public static void mostrarMediaProgramacion() {
        int suma = 0;
        int matriculados = 0;

        for (int i = 0; i < nombres.size(); i++) {
            int posProg = asignaturas.get(i).indexOf("PROG");
            if (posProg != -1) {
                suma += notas.get(i).get(posProg);
                matriculados++;
            }
        }

        System.out.println("\nNOTA MEDIA EN PROGRAMACIÓN (PROG)");
        if (matriculados > 0) {
            double media = (double) suma / matriculados;
            System.out.printf("Media de PROG (%d matriculados/as): %.2f%n", matriculados, media);
        } else {
            System.out.println("Ningún alumno/a está matriculado en PROG.");
        }
    }

    public static void mostrarMediaPorAlumno() {
        System.out.println("\n NOTA MEDIA POR ALUMNO/A");
        for (int i = 0; i < nombres.size(); i++) {
            ArrayList<Integer> notasAlumno = notas.get(i);

            if (notasAlumno.isEmpty()) {
                System.out.println(nombres.get(i) + " -> Sin asignaturas matriculadas.");
            } else {
                int suma = 0;
                for (Integer nota : notasAlumno) {
                    suma += nota;
                }
                double media = (double) suma / notasAlumno.size();
                System.out.printf("%s -> Media: %.2f (en %d asignaturas)%n", nombres.get(i), media, notasAlumno.size());
            }
        }
    }

    private static boolean esAsignaturaValida(String asig) {
        for (String valida : asignaturasValidas) {
            if (valida.equalsIgnoreCase(asig)) {
                return true;
            }
        }
        return false;
    }

    private static int pedirNota(String mensaje) {
        int nota = 0;
        boolean valido = false;
        do {
            try {
                System.out.print(mensaje);
                nota = Integer.parseInt(sc.nextLine().trim());
                if (nota >= 0 && nota <= 10) {
                    valido = true;
                } else {
                    System.out.println("  Error: la nota debe estar entre 0 y 10.");
                }
            } catch (NumberFormatException e) {
                System.out.println("  Error: introduce un número entero válido.");
            }
        } while (!valido);

        return nota;
    }
}