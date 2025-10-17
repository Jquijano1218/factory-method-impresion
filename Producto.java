public abstract class Producto {
    protected int numero;

    public Producto(int numero) {
        this.numero = numero;
    }

    public abstract void print();

    // Método sencillo para crear productos (Factory Method)
    public static Producto crearProducto(String tipo, int numero, String dato) {
        if (tipo.equalsIgnoreCase("impresion")) {
            String color;
            if (dato == null) {
                color = "CMYK";
            } else {
                color = dato;
            }
            return new Impresion(numero, color);
        }

        if (tipo.equalsIgnoreCase("camara")) {
            String marca;
            String modelo;
            if (dato == null) {
                marca = "MarcaDefault";
                modelo = "ModeloDefault";
            } else {
                marca = dato;
                modelo = "ModeloDefault";
            }
            return new Camara(numero, marca, modelo);
        }

        System.out.println("Tipo de producto no válido: " + tipo);
        return null;
    }
}
