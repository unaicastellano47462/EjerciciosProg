public class Figura {

    private double radio;
    protected static final double PI = Math.PI;

    public Figura(double radio) {
        this.radio = radio;
    }

    public double getRadio() {
        return radio;
    }

    public void setRadio(double radio) {
        this.radio = radio;
    }
}