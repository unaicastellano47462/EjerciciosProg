public class Alumno {

    private Integer codigo;
    private String nombre;
    private String domicilio;
    private Integer telefono;

    public Alumno() {
    }

    public Alumno(Integer codigo, String nombre, String domicilio, Integer telefono) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.domicilio = domicilio;
        this.telefono = telefono;
    }

    public Integer getCodigo() {
        return codigo;
    }

    public void setCodigo(Integer codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDomicilio() {
        return domicilio;
    }

    public void setDomicilio(String domicilio) {
        this.domicilio = domicilio;
    }

    public Integer getTelefono() {
        return telefono;
    }

    public void setTelefono(Integer telefono) {
        this.telefono = telefono;
    }

    @Override
    public String toString() {
        return "--- DATOS DEL ALUMNO ---\n" +
                "Código: " + codigo + "\n" +
                "Nombre: " + nombre + "\n" +
                "Domicilio: " + domicilio + "\n" +
                "Teléfono: " + telefono;
    }
}