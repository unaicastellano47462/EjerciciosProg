import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {

    private static Estudio[] estudios;
    private static List<Pelicula> peliculas = new ArrayList<>();

    public static void main(String[] args) {
        crearEstudios();
        crearPeliculas();

        mostrarEstudiosPeliculaMasLarga();
        mostrarEstudioConMasPeliculas();
    }

    private static void crearEstudios() {
        estudios = new Estudio[]{
                new Estudio("Universal", "Los Angeles", "Av. Estudio 1", "www.universal-ejemplo.com",
                        LocalDate.of(1912, 4, 30), "EE. UU.", Arrays.asList("910000001", "910000002")),
                new Estudio("Warner Bros", "California", "Av. Estudio 2", "www.warner-ejemplo.com",
                        LocalDate.of(1923, 4, 4), "EE. UU.", Arrays.asList("910000003")),
                new Estudio("Walt Disney", "Los Angeles", "Av. Estudio 3", "www.disney-ejemplo.com",
                        LocalDate.of(1923, 10, 16), "EE. UU.", Arrays.asList("910000004", "910000005")),
                new Estudio("Paramount", "Los Angeles", "Av. Estudio 4", "www.paramount-ejemplo.com",
                        LocalDate.of(1912, 5, 8), "EE. UU.", Arrays.asList("910000006")),
                new Estudio("20Th Century Fox", "Los Angeles", "Av. Estudio 5", "www.fox-ejemplo.com",
                        LocalDate.of(1935, 5, 31), "EE. UU.", Arrays.asList("910000007"))
        };
    }

    private static void crearPeliculas() {
        peliculas.add(new Pelicula("ET", 1980, 90.7, "Infantil",
                Arrays.asList(estudios[0], estudios[1])));

        peliculas.add(new Pelicula("El rey león", 1994, 97.0, "Infantil",
                Arrays.asList(estudios[1], estudios[2])));

        peliculas.add(new Pelicula("Titanic", 1997, 180.0, "Romántica",
                Arrays.asList(estudios[1])));

        peliculas.add(new Pelicula("Piratas del Caribe", 2003, 220.0, "Aventuras",
                Arrays.asList(estudios[3], estudios[4], estudios[2], estudios[1])));

        peliculas.add(new Pelicula("El señor de los anillos", 2003, 133.0, "Ciencia ficción",
                Arrays.asList(estudios[4])));
    }

    private static void mostrarEstudiosPeliculaMasLarga() {
        if (peliculas.isEmpty()) {
            System.out.println("No hay películas registradas.");
            return;
        }

        double maxDuracion = peliculas.get(0).getDuracion();
        for (Pelicula p : peliculas) {
            if (p.getDuracion() > maxDuracion) {
                maxDuracion = p.getDuracion();
            }
        }

        System.out.println("--- ESTUDIO(S) DE LA PELÍCULA MÁS LARGA ---");
        for (Pelicula p : peliculas) {
            if (Double.compare(p.getDuracion(), maxDuracion) == 0) {
                System.out.println("Película: " + p.getTitulo() + " (" + p.getDuracion() + " min)");
                System.out.println("Producida por:");
                for (Estudio e : p.getListaEstudios()) {
                    System.out.println("- " + e.getNombre());
                }
            }
        }
    }

    private static void mostrarEstudioConMasPeliculas() {
        if (estudios.length == 0 || peliculas.isEmpty()) {
            System.out.println("\nNo hay suficientes datos para calcular el estudio con más películas.");
            return;
        }

        int[] contadorPeliculas = new int[estudios.length];

        for (int i = 0; i < estudios.length; i++) {
            for (Pelicula p : peliculas) {
                if (p.getListaEstudios().contains(estudios[i])) {
                    contadorPeliculas[i]++;
                }
            }
        }

        int maxPeliculas = 0;
        for (int cantidad : contadorPeliculas) {
            if (cantidad > maxPeliculas) {
                maxPeliculas = cantidad;
            }
        }

        System.out.println("\n--- ESTUDIO(S) CON MÁS PELÍCULAS PRODUCIDAS ---");
        for (int i = 0; i < estudios.length; i++) {
            if (contadorPeliculas[i] == maxPeliculas) {
                System.out.println("- " + estudios[i].getNombre() + " (" + maxPeliculas + " películas)");
            }
        }
    }
}