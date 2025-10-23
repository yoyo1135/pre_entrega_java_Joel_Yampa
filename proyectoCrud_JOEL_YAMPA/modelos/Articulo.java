package modelos;

public class Articulo extends Entidad {
    private String descripcion;
    private double precio;

    // Constructor para crear sin ID (lo genera el service)
    public Articulo(String descripcion, double precio) {
        this.descripcion = descripcion;
        this.precio = precio;
    }

    // Constructor completo (si hiciera falta cargar manualmente)
    public Articulo(int id, String descripcion, double precio) {
        this.id = id;
        this.descripcion = descripcion;
        this.precio = precio;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("ID: " + id + " | Descripcion: " + descripcion + " | Precio: $" + precio);
    }
}