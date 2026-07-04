package app;

import dao.UserDAO;
import model.Producto;
import model.User;
import service.ProductoService;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Main {

    private static final ProductoService productoService = new ProductoService();
    private static final Scanner sc = new Scanner(System.in);
    private static final UserDAO userDAO = new UserDAO();

    public static void main(String[] args) {

        String user;
        String pass;

        System.out.println("Ingrese su Usuario: ");
        user = sc.nextLine();

        System.out.println("Ingrese su Contraseña: ");
        pass = sc.nextLine();

        User acceso = userDAO.login(user, pass);

        if (acceso != null) {
            System.out.println("Bienvenido, " + acceso.getNombre());
            mostrarMenu();
        } else {
            System.out.println("Usuario o contraseña incorrectos.");
        }
    }

    private static void mostrarMenu() {

        int opcion;

        do {
            System.out.println("\n=== CRUD PRODUCTOS ===");
            System.out.println("1. Listar");
            System.out.println("2. Registrar");
            System.out.println("3. Actualizar");
            System.out.println("4. Eliminar");
            System.out.println("5. Buscar por ID");
            System.out.println("6. Salir");
            System.out.println("Opción a elegir:");

            opcion = sc.nextInt();
            sc.nextLine(); // limpia el salto de línea pendiente

            switch (opcion) {
                case 1 -> listar();
                case 2 -> registrar();
                case 3 -> actualizar();
                case 4 -> eliminar();
                case 5 -> buscarPorId();
                case 6 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción invalida");
            }

        } while (opcion != 6);
    }

    private static void listar() {

        List<Producto> productos = productoService.listar();

        if (productos.isEmpty()) {
            System.out.println("No hay productos registrados.");
            return;
        }

        productos.forEach(System.out::println);
    }

    private static void registrar() {

        Producto producto = new Producto();

        System.out.println("Nombre: ");
        producto.setNombre(sc.nextLine());

        System.out.println("Descripción: ");
        producto.setDescripcion(sc.nextLine());

        System.out.println("Precio: ");
        producto.setPrecio(sc.nextDouble());
        sc.nextLine();

        System.out.println("Stock: ");
        producto.setStock(sc.nextInt());
        sc.nextLine();

        System.out.println("Categoría: ");
        producto.setCategoria(sc.nextLine());

        boolean resultado = productoService.insertar(producto);

        if (resultado) {
            System.out.println("Producto registrado con éxito.");
        } else {
            System.out.println("No se pudo registrar el producto.");
        }
    }

    private static void actualizar() {

        System.out.println("Ingrese el ID del producto a actualizar: ");
        int id = sc.nextInt();
        sc.nextLine();

        Optional<Producto> resultado = productoService.buscarPorId(id);

        if (resultado.isEmpty()) {
            System.out.println("Producto no encontrado.");
            return;
        }

        Producto producto = resultado.get();

        System.out.println("Nombre actual (" + producto.getNombre() + "): ");
        producto.setNombre(sc.nextLine());

        System.out.println("Descripción actual (" + producto.getDescripcion() + "): ");
        producto.setDescripcion(sc.nextLine());

        System.out.println("Precio actual (" + producto.getPrecio() + "): ");
        producto.setPrecio(sc.nextDouble());
        sc.nextLine();

        System.out.println("Stock actual (" + producto.getStock() + "): ");
        producto.setStock(sc.nextInt());
        sc.nextLine();

        System.out.println("Categoría actual (" + producto.getCategoria() + "): ");
        producto.setCategoria(sc.nextLine());

        boolean actualizado = productoService.actualizar(producto);

        if (actualizado) {
            System.out.println("Producto actualizado con éxito.");
        } else {
            System.out.println("No se pudo actualizar el producto.");
        }
    }

    private static void eliminar() {

        System.out.println("Ingrese el ID del producto a eliminar: ");
        int id = sc.nextInt();
        sc.nextLine();

        Optional<Producto> resultado = productoService.buscarPorId(id);

        if (resultado.isEmpty()) {
            System.out.println("Producto no encontrado.");
            return;
        }

        boolean eliminado = productoService.eliminar(resultado.get());

        if (eliminado) {
            System.out.println("Producto eliminado con éxito.");
        } else {
            System.out.println("No se pudo eliminar el producto.");
        }
    }

    private static void buscarPorId() {

        System.out.println("Ingrese el ID del producto a buscar: ");
        int id = sc.nextInt();
        sc.nextLine();

        Optional<Producto> resultado = productoService.buscarPorId(id);

        resultado.ifPresentOrElse(
                System.out::println,
                () -> System.out.println("Producto no encontrado.")
        );
    }
}