import dao.*;
import java.util.Scanner;
import modelo.*;

public class Main {

    static Scanner sc =
            new Scanner(System.in);

    static ProductoDAO productoDAO =
            new ProductoDAO();

    static ClienteDAO clienteDAO =
            new ClienteDAO();

    static ProveedorDAO proveedorDAO =
            new ProveedorDAO();

    static MovimientoDAO movimientoDAO =
            new MovimientoDAO();

    static final int VALOR_CRITICO = 5;

    // Punto de entrada del sistema
    public static void main(String[] args) {

        int opcion;

        do {

            System.out.println("\n=== COALA STOCK ===");

            System.out.println("1. Agregar Producto");
            System.out.println("2. Registrar Ingreso");
            System.out.println("3. Registrar Egreso");
            System.out.println("4. Buscar Producto");
            System.out.println("5. Listar Productos");
            System.out.println("6. Ordenar Productos");
            System.out.println("7. Movimientos");
            System.out.println("0. Salir");

            opcion = sc.nextInt();
            sc.nextLine();

            switch(opcion) {

                case 1:
                    agregarProducto();
                    break;

                case 2:
                    registrarIngreso();
                    break;

                case 3:
                    registrarEgreso();
                    break;

                case 4:
                    buscarProducto();
                    break;

                case 5:
                    listarProductos();
                    break;

                case 6:
                    productoDAO.ordenarPorNombre();
                    break;

                case 7:
                    movimientoDAO.listarMovimientos();
                    break;
            }

        } while(opcion != 0);
    }

    // Registra un nuevo producto en la base de datos
    private static void agregarProducto() {

        try {

            System.out.print("Nombre:");

            String nombre = sc.nextLine();

            System.out.print("Stock:");

            int stock = sc.nextInt();

            productoDAO.insertar(
                    new Producto(
                            0,
                            nombre,
                            stock
                    )
            );

        } catch(Exception e) {

            System.out.println(
                    "Dato inválido"
            );

            sc.nextLine();
        }
    }

    // Registra el ingreso de mercadería y actualiza el stock
    private static void registrarIngreso() {

        try {

            System.out.print(
                    "Producto:"
            );

            String nombre =
                    sc.nextLine();

            Producto p =
                    productoDAO
                            .buscarPorNombre(nombre);

            if(p == null) {
                System.out.println(
                        "No existe"
                );
                return;
            }

            System.out.print(
                    "Cantidad:"
            );

            int cantidad =
                    sc.nextInt();

            sc.nextLine();

            System.out.print(
                    "Proveedor:"
            );

            String proveedor =
                    sc.nextLine();

            proveedorDAO.insertar(
                    new Proveedor(
                            0,
                            proveedor
                    )
            );

            productoDAO.actualizarStock(
                    p.getId(),
                    p.getStock()+cantidad
            );

            System.out.println(
                    "Ingreso registrado"
            );

        } catch(Exception e) {

            System.out.println(
                    "Error:"+e.getMessage()
            );
        }
    }

    // Registra la venta de un producto, actualiza stock y verifica alertas
    private static void registrarEgreso() {

        try {

            System.out.print(
                    "Producto:"
            );

            String nombre =
                    sc.nextLine();

            Producto p =
                    productoDAO
                            .buscarPorNombre(nombre);

            if(p == null)
                return;

            System.out.print(
                    "Cantidad:"
            );

            int cantidad =
                    sc.nextInt();

            if(cantidad > p.getStock())
                throw new Exception(
                        "Stock insuficiente"
                );

            sc.nextLine();

            System.out.print(
                    "Cliente:"
            );

            String cliente =
                    sc.nextLine();

            clienteDAO.insertar(
                    new Cliente(
                            0,
                            cliente
                    )
            );

            int nuevoStock =
                    p.getStock()-cantidad;

            productoDAO.actualizarStock(
                    p.getId(),
                    nuevoStock
            );

            if(nuevoStock < VALOR_CRITICO) {

                System.out.println(
                        "ALERTA STOCK BAJO"
                );
            }

            System.out.println(
                    "Egreso registrado"
            );

        } catch(Exception e) {

            System.out.println(
                    e.getMessage()
            );
        }
    }

    // Busca un producto por nombre y muestra su stock
    private static void buscarProducto() {

        System.out.print(
                "Nombre:"
        );

        String nombre =
                sc.nextLine();

        Producto p =
                productoDAO
                        .buscarPorNombre(nombre);

        if(p != null) {

            System.out.println(
                    p.getNombre()
            );

            System.out.println(
                    p.getStock()
            );
        }
    }

    // Muestra todos los productos almacenados
    private static void listarProductos() {

        for(Producto p :
                productoDAO.listar()) {

            System.out.println(
                    p.getId()+" "+
                    p.getNombre()+" "+
                    p.getStock()
            );
        }
    }
}