import java.util.*;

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
                    case 4 -> convertirAArray();
                    case 5 -> mostrarCantidadElementos();
                    case 6 -> insertarAlFinal();
                    case 7 -> insertarEnPosicion();
                    case 8 -> borrarEnPosicion();
                    case 9 -> calcularSumaYMedia();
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
            System.out.println("\nValor máximo: " + Collections.max(lista));
            System.out.println("Valor mínimo: " + Collections.min(lista));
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

    public static void convertirAArray() {
        Double[] arrayNumeros = lista.toArray(new Double[0]);
        Arrays.sort(arrayNumeros);
        System.out.println("\nContenido del array convertido: " + Arrays.toString(arrayNumeros));
    }

    public static void mostrarCantidadElementos() {
        if (!lista.isEmpty()) {
            System.out.println("\nLa lista contiene " + lista.size() + " elementos.");
        } else {
            System.out.println("\nLa lista está vacía.");
        }
    }

    public static void insertarAlFinal() {
        double num = pedirNumero("Introduce el número a insertar al final: ");
        lista.add(num);
        System.out.println("\nNúmero " + num + " insertado al final de la lista.");

        mostarLista();
    }

    public static void insertarEnPosicion() {
        int pos = pedirPosicion("Introduce la posición donde insertar (0 a " + lista.size() + "): ");

        if (pos >= 0 && pos <= lista.size()) {
            double num = pedirNumero("Introduce el número a insertar: ");
            lista.add(pos, num);
            System.out.println("Elemento " + num + " insertado en la posición " + pos + ".");
        } else {
            System.out.println("Error: posición fuera de rango.");
        }

        mostarLista();
    }

    public static void borrarEnPosicion() {
        if (lista.isEmpty()) {
            System.out.println("La lista está vacía, no se puede borrar nada.");
            return;
        }

        int pos = pedirPosicion("Introduce la posición a borrar (0 a " + (lista.size() - 1) + "): ");

        if (pos >= 0 && pos < lista.size()) {
            Double borrado = lista.remove(pos);
            System.out.println("Se ha borrado el elemento " + borrado + " de la posición " + pos + ".");
        } else {
            System.out.println("Error: posición fuera de rango.");
        }

        mostarLista();
    }

    public static void calcularSumaYMedia() {
        if (lista.isEmpty()) {
            System.out.println("La lista está vacía, no se puede calcular la suma ni la media.");
            return;
        }

        double suma = 0;
        for (Double num : lista) {
            suma += num;
        }
        double media = suma / lista.size();

        System.out.println("Suma total: " + suma);
        System.out.println("Media aritmética: " + media);
    }

    public static void mostarLista() {
        System.out.println("Elementos de la lista:");
        for (Double elemento : lista) {
            System.out.print(elemento + "  ");
        }
        System.out.println();
    }

    private static double pedirNumero(String mensaje) {
        double numero = 0;
        boolean valido = false;
        do {
            try {
                System.out.print(mensaje);
                String entrada = sc.nextLine().replace(",", ".");
                numero = Double.parseDouble(entrada);
                valido = true;
            } catch (NumberFormatException e) {
                System.out.println("Error: debes introducir un número real válido.");
            }
        } while (!valido);
        return numero;
    }

    private static int pedirPosicion(String mensaje) {
        int pos = 0;
        boolean valido = false;
        do {
            try {
                System.out.print(mensaje);
                pos = Integer.parseInt(sc.nextLine().trim());
                valido = true;
            } catch (NumberFormatException e) {
                System.out.println("Error: debes introducir un número entero para la posición.");
            }
        } while (!valido);
        return pos;
    }
}