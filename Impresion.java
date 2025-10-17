public class Impresion extends Producto {
    private String color;

    public Impresion(String color) {
        this.color = color;
    }

    @Override
    public void print() {
        System.out.println("Impresión en color: " + color);
    }
}
