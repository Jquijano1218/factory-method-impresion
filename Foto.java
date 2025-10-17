public class Foto extends Producto {
    private String fichero;

    public Foto(String fichero) {
        this.fichero = fichero;
    }

    @Override
    public void print() {
        System.out.println("Imprimiendo foto desde el fichero: " + fichero);
    }
}
