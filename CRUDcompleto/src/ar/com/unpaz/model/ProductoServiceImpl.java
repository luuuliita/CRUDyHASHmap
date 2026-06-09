package ar.com.unpaz.model;

import java.util.ArrayList;

public class ProductoServiceImpl implements ProductoService {
    private ArrayList<Producto> listaProductos = new ArrayList<>();

    @Override
    public void altaProducto(Producto producto) {
        if (buscarProducto(producto.getCodigo()) != null) {
            System.out.println("Error: Ya existe un producto con el código " + producto.getCodigo());
            return;
        }
        listaProductos.add(producto);
        System.out.println("Producto registrado con éxito.");
    }

    @Override
    public Producto buscarProducto(String codigo) {
        return listaProductos.stream()
                .filter(p -> p.getCodigo().equals(codigo))
                .findFirst()
                .orElse(null);
    }

    @Override
    public void modificacionProducto(String codigo, String nuevaDesc, Double nuevoPrecio) {
        Producto p = buscarProducto(codigo);
        
        if (p == null) {
            System.out.println("Error: No se encontró el producto para modificar.");
            return;
        }
        
        p.setDescripcion(nuevaDesc);
        p.setPrecio(nuevoPrecio);
        System.out.println("Producto modificado correctamente.");
    }

    @Override
    public void bajaProducto(String codigo) {
        Producto p = buscarProducto(codigo);
        
        if (p == null) {
            System.out.println("Error: No se encontró el producto para dar de baja.");
            return;
        }
        
        listaProductos.remove(p);
        System.out.println("Producto eliminado del sistema.");
    }

    @Override
    public void listarProductos() {
        if (listaProductos.isEmpty()) {
            System.out.println("No hay productos cargados en el sistema.");
            return;
        }

        System.out.println("------ LISTA DE PRODUCTOS ------");
        listaProductos.stream().forEach(p -> {
            p.mostrarDatos();
            System.out.println("--------------------------------");
        });
    }
}