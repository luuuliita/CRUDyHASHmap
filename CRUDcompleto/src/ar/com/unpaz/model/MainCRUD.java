package ar.com.unpaz.model;
import java.util.Scanner;

public class MainCRUD {
    public static void main(String[] args) {
        ProductoService servicio = new ProductoServiceImpl();
        Scanner scanner = new Scanner(System.in);
        String opcion;

        servicio.altaProducto(new Producto("P01", "Coca Cola 2L", 2800.0));
        servicio.altaProducto(new Producto("P02", "Papas Lays Clásicas", 1500.0));

        do {
            System.out.println("-CRUD DE PRODUCTOS-");
            System.out.println("1. Alta de Producto");
            System.out.println("2. Modificación de Producto");
            System.out.println("3. Baja de Producto");
            System.out.println("4. Buscar Producto");
            System.out.println("5. Listar Productos");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextLine(); 

            switch (opcion) {
                case "1" -> {
                    System.out.println("--- ALTA ---");
                    System.out.print("Código: ");
                    String cod = scanner.nextLine();
                    System.out.print("Descripción: ");
                    String desc = scanner.nextLine();
                    System.out.print("Precio: ");
                    Double precio = scanner.nextDouble();
                    scanner.nextLine(); 
                    
                    servicio.altaProducto(new Producto(cod, desc, precio));
                }
                case "2" -> {
                    System.out.println("--- MODIFICA2 ---");
                    System.out.print("Ingrese el código del producto a modificar: ");
                    String codMod = scanner.nextLine();
                    
                    if (servicio.buscarProducto(codMod) != null) {
                        System.out.print("Nueva Descripción: ");
                        String nDesc = scanner.nextLine();
                        System.out.print("Nuevo Precio: ");
                        Double nPrecio = scanner.nextDouble();
                        scanner.nextLine(); 
                        
                        servicio.modificacionProducto(codMod, nDesc, nPrecio);
                    } else {
                        System.out.println("Ese producto no existe.");
                    }
                }
                case "3" -> {
                    System.out.println("--- BAJA ---");
                    System.out.print("Ingrese el código del producto a eliminar: ");
                    String codBaja = scanner.nextLine();
                    servicio.bajaProducto(codBaja);
                }
                case "4" -> {
                    System.out.println("--- BUSCAR ---");
                    System.out.print("Ingrese el código a buscar: ");
                    String codBusqueda = scanner.nextLine();
                    Producto encontrado = servicio.buscarProducto(codBusqueda);
                    
                    if (encontrado != null) {
                        System.out.println("|Datos del Producto|");
                        encontrado.mostrarDatos();
                    } else {
                        System.out.println("Producto no encontrado.");
                    }
                }
                case "5" -> servicio.listarProductos();
                case "0" -> System.out.println("Saliendo del sistema...");
                default -> System.out.println("Opción inválida.");
            }
        } while (!opcion.equals("0"));

        scanner.close();
    }
}
