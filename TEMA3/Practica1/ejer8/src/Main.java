import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numAlumnos = pedirEnteroPositivo(sc, "Introduce el número de alumnos: ");
        int numAsignaturas = pedirEnteroPositivo(sc, "Introduce el número de asignaturas: ");

        double[][] notas = new double[numAlumnos][numAsignaturas];

        rellenarNotas(notas, sc);
        mostrarMediasAlumnos(notas);
        mostrarMediasAsignaturas(notas);
        mostrarExtremos(notas);

        sc.close();
    }

    public static int pedirEnteroPositivo(Scanner sc, String mensaje) {
        int numero = 0;
        boolean valido = false;

        while (!valido) {
            try {
                System.out.print(mensaje);
                numero = sc.nextInt();
                if (numero <= 0) {
                    System.out.println("Error: El número debe ser mayor que 0.");
                } else {
                    valido = true;
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: Debes introducir un número entero.");
                sc.nextLine();
            }
        }
        return numero;
    }

    public static double pedirNotaValida(Scanner sc, String mensaje) {
        double nota = 0;
        boolean valido = false;

        while (!valido) {
            try {
                System.out.print(mensaje);
                nota = sc.nextDouble();
                if (nota < 0 || nota > 10) {
                    System.out.println("Error: La nota debe estar entre 0 y 10.");
                } else {
                    valido = true;
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: Debes introducir un número válido (usa coma para decimales si tu sistema está en español).");
                sc.nextLine();
            }
        }
        return nota;
    }

    public static void rellenarNotas(double[][] notas, Scanner sc) {
        System.out.println("\n--- INTRODUCCIÓN DE NOTAS ---");
        for (int i = 0; i < notas.length; i++) {
            System.out.println("Alumno " + (i + 1) + ":");
            for (int j = 0; j < notas[i].length; j++) {
                notas[i][j] = pedirNotaValida(sc, "  Nota asignatura " + (j + 1) + ": ");
            }
        }
    }

    public static double calcularMediaAlumno(double[][] notas, int alumno) {
        double suma = 0;
        for (int j = 0; j < notas[alumno].length; j++) {
            suma += notas[alumno][j];
        }
        return suma / notas[alumno].length;
    }

    public static void mostrarMediasAlumnos(double[][] notas) {
        System.out.println("\n--- MEDIA POR ALUMNO ---");
        for (int i = 0; i < notas.length; i++) {
            System.out.printf("Alumno %d: %.2f%n", (i + 1), calcularMediaAlumno(notas, i));
        }
    }

    public static double calcularMediaAsignatura(double[][] notas, int asignatura) {
        double suma = 0;
        for (int i = 0; i < notas.length; i++) {
            suma += notas[i][asignatura];
        }
        return suma / notas.length;
    }

    public static void mostrarMediasAsignaturas(double[][] notas) {
        System.out.println("\n--- MEDIA POR ASIGNATURA ---");
        for (int j = 0; j < notas[0].length; j++) {
            System.out.printf("Asignatura %d: %.2f%n", (j + 1), calcularMediaAsignatura(notas, j));
        }
    }

    public static double obtenerNotaMaxima(double[][] notas) {
        double max = notas[0][0];
        for (double[] fila : notas) {
            for (double nota : fila) {
                if (nota > max) {
                    max = nota;
                }
            }
        }
        return max;
    }

    public static double obtenerNotaMinima(double[][] notas) {
        double min = notas[0][0];
        for (double[] fila : notas) {
            for (double nota : fila) {
                if (nota < min) {
                    min = nota;
                }
            }
        }
        return min;
    }

    public static void mostrarExtremos(double[][] notas) {
        System.out.println("\n--- NOTAS EXTREMAS ---");
        System.out.printf("Nota más alta: %.2f%n", obtenerNotaMaxima(notas));
        System.out.printf("Nota más baja: %.2f%n", obtenerNotaMinima(notas));
    }
}