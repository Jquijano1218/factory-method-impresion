import java.util.*;

public class Pedido {
    private Cliente cliente;
    private Producto[] productos;
    private Date fecha;
    private int numeroTarjetaCredito;

    public Pedido(Cliente cliente, Producto[] productos, Date fecha, int numeroTarjetaCredito) {
        this.cliente = cliente;
        this.productos = productos;
        this.fecha = fecha;
        this.numeroTarjetaCredito = numeroTarjetaCredito;
    }

    public void mostrarPedido() {
        System.out.println("===== DETALLES DEL PEDIDO =====");
        System.out.println("Cliente: " + cliente.getNombre() + " | Cédula: " + cliente.getCedula());
        System.out.println("Fecha: " + fecha);
        System.out.println("Productos solicitados:");
        for (Producto p : productos) {
            if (p != null) {
                p.print();
                System.out.println();
            }
        }
    }

    public static void main(String[] args) {
        // Crear cliente
        Cliente cliente1 = new Cliente("1010", "Laura Torres");

        // Crear fotos
        Foto f1 = new Foto(1, "gato.png");
        Foto f2 = new Foto(2, "perro.png");
        List<Foto> listaFotos = Arrays.asList(f1, f2);

        // Crear productos con el método Factory sencillo
        Impresion impresion = (Impresion) Producto.crearProducto("impresion", 1, "RGB");
        impresion.setFotos(listaFotos);

        Camara camara = (Camara) Producto.crearProducto("camara", 2, "Canon");

        // Crear lista de productos
        Producto[] listaProductos = { impresion, camara };

        // Crear pedido principal
        Pedido pedido = new Pedido(cliente1, listaProductos, new Date(), 12345678);

        // Mostrar pedido
        pedido.mostrarPedido();
    }
}
