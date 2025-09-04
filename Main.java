package figuras;

public class Main {
    public static void main(String[] args) {
        Figura f1 = new Circulo();
        Figura f2 = new Triangulo();
        Figura f3 = new Cuadrado();

        f1.dibujar();
        f2.dibujar();
        f3.dibujar();
    }
}
