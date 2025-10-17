import java.util.List;

public class Impresion extends Producto {
    private String color;
    private List<Foto> fotos;

    public Impresion(int numero, String color) {
        super(numero);
        this.color = color;
    }

    public void setFotos(List<Foto> fotos) {
        this.fotos = fotos;
    }

    @Override
    public void print() {
        System.out.println("Impresión #" + numero + " - Color: " + color);
        if (fotos != null) {
            System.out.println("Fotos incluidas:");
            for (Foto f : fotos) {
                f.print();
            }
        }
    }
}
