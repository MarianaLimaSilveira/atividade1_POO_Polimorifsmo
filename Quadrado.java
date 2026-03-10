public class Quadrado implements Poligono {
    private double lado;

    public Quadrado(double lado) {
        this.lado = lado;
    }

    public double getLado() {
        return lado;
    }

    public void setLado(double lado) {
        this.lado = lado;
    }



    public double calcularArea() {
        return lado * lado;
    }

    public double calculaPerimetro() {
        return 4 * lado;
    }



    @Override
    public String toString() {
        return "Quadrado: lado = " + lado;
    }
}