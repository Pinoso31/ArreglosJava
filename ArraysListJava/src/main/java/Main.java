import javax.swing.*;
import ni.edu.uam.Servicios.ProductoServicio;
public class Main {
    static  void main() {
        /*List<Producto> productos = new ArrayList<>();

        double monto = 0, total = 0;
        Producto cafe = new Producto("Cafe", 2, 45);
        Producto pizza = new Producto ("Pizza", 5, 255);

        productos.add(cafe);
        productos.add(pizza);

        for ( Producto producto : productos) {
            System.out.println(producto);
            total = producto.getCantidad() + producto.getPrecio();
            monto += total;
        }

        System.out.println("Monto total : " + monto);

*/
        String menu = " Jaguar Coffee \n1. Agregar \n2. Ver \n3. Salir \nOpcion:";
        String nombre, precio, cantidad, opcion = "0";
        do {
            opcion = JOptionPane.showInputDialog(null, menu);
            switch (opcion) {
                case "1" -> {
                    nombre = JOptionPane.showInputDialog(null, "Nombre del Producto : ");
                    precio = JOptionPane.showInputDialog(null, "Precio del Producto : ");
                    cantidad = JOptionPane.showInputDialog(null, "cantidad del Producto : ");
                    productos.agregarProducto(nombre, Double.parseDouble(precio), Integer.parseInt(cantidad));
                }
                case "2" -> {
                    JOptionPane.showMessageDialog(null, productos.getFactura());

                }
                case "3" -> {
                    JOptionPane.showMessageDialog(null, "gracias por su compra");

                }
                default -> JOptionPane.showMessageDialog(null, "Opcion invalida");
            }


        }while(!opcion.equals("3"));
    }
}
