public class Circunferencia extends Figura {

    public Circunferencia(double radio) {
        super(radio);
    }

    public double calcularCircunferencia() {
        return 2 * PI * getRadio();
    }

    public double calcularArea() {
        return PI * getRadio() * getRadio();
    }
}