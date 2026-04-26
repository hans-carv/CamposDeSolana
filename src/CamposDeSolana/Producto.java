package CamposDeSolana;

public class Producto {

    private int idProducto;
    private String nombreProducto;
    private String tipoVino;
    private double precio;
    private int stock;
    private String rutaImagen;
    private String descripcion;

    public Producto() {}


    public Producto(String nombreProducto, String tipoVino, double precio, int stock, String rutaImagen, String descripcion) {
        this.nombreProducto = nombreProducto;
        this.tipoVino = tipoVino;
        this.precio = precio;
        this.stock = stock;
        this.rutaImagen = rutaImagen;
        this.descripcion = descripcion;
    }


    public Producto(int idProducto, String nombreProducto, String tipoVino, double precio, int stock, String rutaImagen, String descripcion) {
        this.idProducto = idProducto;
        this.nombreProducto = nombreProducto;
        this.tipoVino = tipoVino;
        this.precio = precio;
        this.stock = stock;
        this.rutaImagen = rutaImagen;
        this.descripcion = descripcion;
    }

    public int getIdProducto() { return idProducto; }
    public void setIdProducto(int idProducto) { this.idProducto = idProducto; }

    public String getNombreProducto() { return nombreProducto; }
    public void setNombreProducto(String nombreProducto) { this.nombreProducto = nombreProducto; }

    public String getTipoVino() { return tipoVino; }
    public void setTipoVino(String tipoVino) { this.tipoVino = tipoVino; }

    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }

    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }

    // NUEVOS GETTERS Y SETTERS
    public String getRutaImagen() { return rutaImagen; }
    public void setRutaImagen(String rutaImagen) { this.rutaImagen = rutaImagen; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    @Override
    public String toString() {
        return "Producto{" +
                "idProducto=" + idProducto +
                ", nombreProducto='" + nombreProducto + '\'' +
                ", tipoVino='" + tipoVino + '\'' +
                ", precio=" + precio +
                ", stock=" + stock +
                ", rutaImagen='" + rutaImagen + '\'' +
                ", descripcion='" + descripcion + '\'' +
                '}';
    }
}