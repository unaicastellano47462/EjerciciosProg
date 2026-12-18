import java.util.ArrayList;
import java.util.List;

public class Pelicula {

    private String titulo;
    private Integer anio;
    private Double duracion;
    private String tipo;
    private List<Estudio> listaEstudios;

    public Pelicula() {
        this.listaEstudios = new ArrayList<>();
    }

    public Pelicula(String titulo, Integer anio, Double duracion, String tipo, List<Estudio> listaEstudios) {
        this.titulo = titulo;
        this.anio = anio;
        this.duracion = duracion;
        this.tipo = tipo;
        this.listaEstudios = (listaEstudios != null) ? new ArrayList<>(listaEstudios) : new ArrayList<>();
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Integer getAnio() {
        return anio;
    }

    public void setAnio(Integer anio) {
        this.anio = anio;
    }

    public Double getDuracion() {
        return duracion;
    }

    public void setDuracion(Double duracion) {
        this.duracion = duracion;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public List<Estudio> getListaEstudios() {
        return listaEstudios;
    }

    public void setListaEstudios(List<Estudio> listaEstudios) {
        this.listaEstudios = listaEstudios;
    }

    public void anadirEstudio(Estudio estudio) {
        this.listaEstudios.add(estudio);
    }

    @Override
    public String toString() {
        StringBuilder nombresEstudios = new StringBuilder();
        for (int i = 0; i < listaEstudios.size(); i++) {
            nombresEstudios.append(listaEstudios.get(i).getNombre());
            if (i < listaEstudios.size() - 1) {
                nombresEstudios.append(", ");
            }
        }
        return titulo + " (" + anio + ") - " + duracion + " min - " + tipo +
                " | Estudios: " + nombresEstudios;
    }
}