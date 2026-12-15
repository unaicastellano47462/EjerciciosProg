import java.time.LocalDate;
import java.time.Period;

public class Persona {

    private String nombre;
    private Integer dNacimiento;
    private Integer mNacimiento;
    private Integer aNacimiento;
    private String direccion;
    private String codigoPostal;
    private String ciudad;

    public Persona() {
    }

    public Persona(String nombre, Integer dNacimiento, Integer mNacimiento, Integer aNacimiento,
                   String direccion, String codigoPostal, String ciudad) {
        this.nombre = nombre;
        this.dNacimiento = dNacimiento;
        this.mNacimiento = mNacimiento;
        this.aNacimiento = aNacimiento;
        this.direccion = direccion;
        this.codigoPostal = codigoPostal;
        this.ciudad = ciudad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Integer getdNacimiento() {
        return dNacimiento;
    }

    public void setdNacimiento(Integer dNacimiento) {
        this.dNacimiento = dNacimiento;
    }

    public Integer getmNacimiento() {
        return mNacimiento;
    }

    public void setmNacimiento(Integer mNacimiento) {
        this.mNacimiento = mNacimiento;
    }

    public Integer getaNacimiento() {
        return aNacimiento;
    }

    public void setaNacimiento(Integer aNacimiento) {
        this.aNacimiento = aNacimiento;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getCodigoPostal() {
        return codigoPostal;
    }

    public void setCodigoPostal(String codigoPostal) {
        this.codigoPostal = codigoPostal;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public LocalDate getFechaNacimiento() {
        return LocalDate.of(aNacimiento, mNacimiento, dNacimiento);
    }

    public int getEdad() {
        return Period.between(getFechaNacimiento(), LocalDate.now()).getYears();
    }

    public boolean esMayorDeEdad() {
        return getEdad() >= 18;
    }

    @Override
    public String toString() {
        return nombre + " (" + dNacimiento + "/" + mNacimiento + "/" + aNacimiento + ") - " +
                direccion + ", " + codigoPostal + " " + ciudad;
    }
}