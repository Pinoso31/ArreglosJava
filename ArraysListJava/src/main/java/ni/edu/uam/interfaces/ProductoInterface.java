package ni.edu.uam.interfaces;
import ni.edu.uam.Modelos.Producto;
import java.util.List;

public interface ProductoInterface {

    public void agregarProductos(String nombre, int  cantidad, double precio);

    public List < Producto > getProductos();
}
