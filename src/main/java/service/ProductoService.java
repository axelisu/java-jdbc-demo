package service;

import dao.ProductoDAO;
import model.Producto;

import java.util.List;
import java.util.Optional;
import java.util.logging.Logger;

public class ProductoService {

    private final ProductoDAO productoDAO;
    private final Logger logger = Logger.getLogger(ProductoService.class.getName());

    public ProductoService() {
        this.productoDAO = new ProductoDAO();
    }

    public List<Producto> listar() {
        return productoDAO.listar();
    }

    public Optional<Producto> buscarPorId(int id) {
        return productoDAO.buscarPorId(id);
    }

    public boolean insertar(Producto producto) {

        if (!esValido(producto)) {
            return false;
        }

        return productoDAO.insertar(producto);
    }

    public boolean actualizar(Producto producto) {

        if (!esValido(producto)) {
            return false;
        }

        return productoDAO.actualizar(producto);
    }

    public boolean eliminar(Producto producto) {
        return productoDAO.eliminar(producto.getId());
    }

    private boolean esValido(Producto producto) {

        if (producto.getNombre() == null || producto.getNombre().isBlank()) {
            logger.warning("El nombre del producto no puede estar vacio.");
            return false;
        }

        if (producto.getPrecio() <= 0) {
            logger.warning("El precio del producto no puede ser menor o igual a 0.");
            return false;
        }

        if (producto.getStock() < 0) {
            logger.warning("El stock del producto no puede ser negativo.");
            return false;
        }

        return true;
    }
}