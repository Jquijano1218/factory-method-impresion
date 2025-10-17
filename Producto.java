public abstract class Producto {

    public abstract void print();

    // 🔹 MÉTODO FACTORY METHOD embebido
    public static Producto crearProducto(String tipo) {
        switch (tipo.toLowerCase()) {
            case "foto":
                return new Foto("foto1.png");
            case "impresion":
                return new Impresion("CMYK");
            default:
                throw new IllegalArgumentException("Tipo de producto no válido: " + tipo);
        }
    }
}
