import java.util.Date;

public class MainApp {
    public static void main(String[] args) {

        // 1️⃣ Crear productos usando el Factory Method embebido
        Producto foto = Producto.crearProducto("foto");
        Producto impresion = Producto.crearProducto("impresion");

        // 2️⃣ Crear cliente
        Cliente cliente1 = new Cliente("1001", "Jorge Quijano");

        // 3️⃣ Crear pedido
        Producto[] productos = { foto, impresion };
        Pedido pedido = new Pedido(cliente1, productos, new Date(), 123456789);

        // 4️⃣ Mostrar el pedido
        pedido.mostrarPedido();
    }
}
