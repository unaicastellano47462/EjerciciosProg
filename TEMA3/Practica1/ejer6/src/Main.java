import java.util.Arrays;
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);

    static int[] codigosVenta = {10, 23, 30, 47, 55, 65, 135, 256, 526, 663};
    static int[] unidadesVendidas = new int[codigosVenta.length];

    public static void main(String[] args) {
        boolean continuar = true;

        System.out.println("(Introduce 0 en el código para finalizar el día)");

        do {
            continuar = introducirVenta();
        } while (continuar);

        mostrarResultadosOrdenados();
    }

    public static boolean introducirVenta() {
        try {
            System.out.print("\nIntroduce un código de venta (0 para salir): ");
            int codigo = sc.nextInt();

            if (codigo == 0) {
                return false;
            }

            int indice = buscarCodigo(codigo);

            if (indice != -1) {
                System.out.print("Introduce el número de unidades vendidas: ");
                int unidades = sc.nextInt();

                unidadesVendidas[indice] += unidades;
                System.out.println("Venta registrada correctamente.");
            } else {
                System.out.println("Error: El código " + codigo + " no es válido.");
            }

        } catch (Exception e) {
            System.out.println("Error de formato. Introduce números enteros.");
            sc.nextLine();
        }
        return true;
    }

    public static int buscarCodigo(int codigo) {
        for (int i = 0; i < codigosVenta.length; i++) {
            if (codigosVenta[i] == codigo) {
                return i;
            }
        }
        return -1;
    }

    public static void mostrarResultadosOrdenados() {
        int[] unidadesOrdenadas = Arrays.copyOf(unidadesVendidas, unidadesVendidas.length);

        Arrays.sort(unidadesOrdenadas);

        int[] unidadesTrabajo = Arrays.copyOf(unidadesVendidas, unidadesVendidas.length);

        System.out.println("\n RESULTADOS  DEL DÍA ");
        System.out.println("CÓDIGO UNIDADES VENDIDAS");

        for (int i = 0; i < unidadesOrdenadas.length; i++) {
            int cantidadActual = unidadesOrdenadas[i];
            boolean encontrado = false;

            for (int j = 0; j < unidadesTrabajo.length && !encontrado; j++) {

                if (unidadesTrabajo[j] == cantidadActual) {
                    System.out.println("  " + codigosVenta[j] + "        " + cantidadActual);

                    unidadesTrabajo[j] = -1;

                    encontrado = true;
                }
            }
        }
    }
}