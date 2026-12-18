import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Estudio {

    private String nombre;
    private String ciudad;
    private String direccion;
    private String direccionWeb;
    private LocalDate fechaFundacion;
    private String pais;
    private List<String> telefonos;

    public Estudio() {
        this.telefonos = new ArrayList<>();
    }

    public Estudio(String nombre, String ciudad, String direccion, String direccionWeb,
                   LocalDate fechaFundacion, String pais, List<String> telefonos) {
        this.nombre = nombre;
        this.ciudad = ciudad;
        this.direccion = direccion;
        this.direccionWeb = direccionWeb;
        this.fechaFundacion = fechaFundacion;
        this.pais = pais;
        this.telefonos = (telefonos != null) ? new ArrayList<>(telefonos) : new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getDireccionWeb() {
        return direccionWeb;
    }

    public void setDireccionWeb(String direccionWeb) {
        this.direccionWeb = direccionWeb;
    }

    public LocalDate getFechaFundacion() {
        return fechaFundacion;
    }

    public void setFechaFundacion(LocalDate fechaFundacion) {
        this.fechaFundacion = fechaFundacion;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public List<String> getTelefonos() {
        return telefonos;
    }

    public void setTelefonos(List<String> telefonos) {
        this.telefonos = telefonos;
    }

    public void anadirTelefono(String telefono) {
        this.telefonos.add(telefono);
    }

    @Override
    public String toString() {
        return nombre + " (" + ciudad + ", " + pais + ") - " + direccion +
                " | Web: " + direccionWeb + " | Fundación: " + fechaFundacion +
                " | Teléfonos: " + telefonos;
    }
}