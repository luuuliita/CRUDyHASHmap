package ar.com.unpaz.model;

public interface ProductoService {
	    void altaProducto(Producto producto);
	    Producto buscarProducto(String codigo);
	    void modificacionProducto(String codigo, String nuevaDesc, Double nuevoPrecio);
	    void bajaProducto(String codigo);
	    void listarProductos();
	}

