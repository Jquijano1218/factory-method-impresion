public class Foto {
    private int id;
    private String fichero;

    public Foto(int id, String fichero) {
        this.id = id;
        this.fichero = fichero;
    }

    public void print() {
        System.out.println("  Foto #" + id + " - Fichero: " + fichero);
    }
}
