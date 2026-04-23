package ni.edu.uam.Modelos;

public class Producto {
    private String nombre;
    private int cantidad;
    private double precio;

    public Producto() {
    }

    public Producto(String nombre, int cantidad, double precio) {
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.precio = precio;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Producto { " + "\n");
        sb.append(" Nombre = ").append(nombre).append('\n');
        sb.append(" Cantidad = " ).append(cantidad).append(('\n'));
        sb.append(" Precio = ").append(precio).append(('\n'));
        sb.append('}');
        return sb.toString();
    }
}
