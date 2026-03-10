public class TrianguloRetangulo implements Poligono {
    private double base;
    private double altura;

    public TrianguloRetangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }

    public double getBase() {
        return base;
    }

    public void setBase(double base) {
        this.base = base;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    @Override
    public double calcularArea() {
        return (base * altura) / 2.0;
    }

    @Override
    public double calculaPerimetro() {
        double hipotenusa = Math.hypot(base, altura);
        return base + altura + hipotenusa;
    }

    @Override
    public String toString() {
        return "Triangulo Retangulo: base = " + base + ", altura = " + altura;
    }
}