public class Teste {
    public static void main(String[] args) {


        Quadrado q = new Quadrado(5);
        System.out.println(q);
        System.out.println("Área: " + q.calcularArea());
        System.out.println("Perímetro: " + q.calculaPerimetro());


        
        TrianguloRetangulo t = new TrianguloRetangulo(3, 4);
        System.out.println(t);
        System.out.println("Área: " + t.calcularArea());
        System.out.println("Perímetro: " + t.calculaPerimetro());
    }
}