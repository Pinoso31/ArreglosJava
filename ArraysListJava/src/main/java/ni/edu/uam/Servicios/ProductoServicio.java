package ni.edu.uam.Servicios;
import ni.edu.uam.Modelos.Producto;
import ni.edu.uam.interfaces.ProductoInterface;

import java.util.ArrayList;
import java.util.List;

    public class ProductoServicio implements ProductoInterface {

        private List<Producto> productos;

        public ProductoServicio() {
            this.productos = new ArrayList<>();

        }


        public void agregarProducto(String nombre, int precio, int cantidad) {
            this.productos.add(new Producto(nombre, precio, cantidad));
        }

        @Override
        public List<Producto> getProductos() {
            return productos;
        }

        public double getMonto() {
            double monto = 0, total = 0;
            for (Producto producto : productos) {
                total = producto.getCantidad() * producto.getPrecio();
                monto += total;
            }
            return monto;
        }

        public StringBuilder getFactura() {
            StringBuilder mensaje = new StringBuilder();


            mensaje.append("factura");
            mensaje.append("\n");
            for (Producto prod : productos) {
                mensaje.append(prod.getNombre());
                mensaje.append(" | ");
                mensaje.append(prod.getPrecio());
                mensaje.append(" | ");
                mensaje.append(prod.getCantidad());
                mensaje.append(" | ");
                mensaje.append("\n");

            }
            mensaje.append(this.getMonto());
            return mensaje;

        }
    }

