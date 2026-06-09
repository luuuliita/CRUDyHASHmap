package ar.com.unpaz.model;

public class Producto {
    private String codigo;
    private String descripcion;
    private Double precio;

    public Producto(String codigo, String descripcion, Double precio) {
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.precio = precio;
    }

    public String getCodigo() { return codigo; }
    public String getDescripcion() { return descripcion; }
    public Double getPrecio() { return precio; }

    public void setCodigo(String codigo) { this.codigo = codigo; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public void setPrecio(Double precio) {
        if (precio >= 0) this.precio = precio;
    }

    public void mostrarDatos() {
        System.out.println("Código: " + this.codigo);
        System.out.println("Descripción: " + this.descripcion);
        System.out.println("Precio: $" + this.precio);
    }
}