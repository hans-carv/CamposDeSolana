package CamposDeSolana;

public class Vino {
    private String nombre, descripcion, precio, rutaImagen;

    public Vino(String nombre, String descripcion, String precio, String rutaImagen) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.rutaImagen = rutaImagen;
    }

    public String getNombre() { return nombre; }
    public String getDescripcion() { return descripcion; }
    public String getPrecio() { return precio; }
    public String getRutaImagen() { return rutaImagen; }
    
    @Override
    public String toString() { return nombre; }
}