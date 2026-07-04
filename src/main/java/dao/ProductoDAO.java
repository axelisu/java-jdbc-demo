package dao;

import model.Producto;
import util.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.logging.Logger;

public class ProductoDAO {

    private final Logger logger = Logger.getLogger(ProductoDAO.class.getName());

    public List<Producto> listar() {

        List<Producto> productos = new ArrayList<>();

        final String sql = "SELECT * FROM productos";

        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs =  ps.executeQuery()) {

            while (rs.next()) {
                Producto producto = new Producto();
                producto.setId(rs.getInt("id"));
                producto.setNombre(rs.getString("nombre"));
                producto.setDescripcion(rs.getString("descripcion"));
                producto.setPrecio(rs.getDouble("precio"));
                producto.setStock(rs.getInt("stock"));
                producto.setCategoria(rs.getString("categoria"));
                producto.setFechaCreacion(rs.getTimestamp("fecha_creacion").toLocalDateTime());

                productos.add(producto);
            }

        } catch (SQLException e) {
            logger.severe(e.getMessage());
        }

        return productos;

    }

    public boolean insertar(Producto producto) {

        final String sql = """
            INSERT INTO productos
            (nombre, descripcion, precio, stock, categoria)
            VALUES (?, ?, ?, ?, ?)
            """;

        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);) {

            ps.setString(1, producto.getNombre());
            ps.setString(2, producto.getDescripcion());
            ps.setDouble(3, producto.getPrecio());
            ps.setInt(4, producto.getStock());
            ps.setString(5, producto.getCategoria());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            logger.severe(e.getMessage());
        }
        return false;
    }

    public boolean actualizar(Producto producto) {

        final String sql = """
            UPDATE productos
            SET nombre = ?,
                descripcion = ?,
                precio = ?,
                stock = ?,
                categoria = ?
            WHERE id = ?
            """;

        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);) {

            ps.setString(1, producto.getNombre());
            ps.setString(2, producto.getDescripcion());
            ps.setDouble(3, producto.getPrecio());
            ps.setInt(4, producto.getStock());
            ps.setString(5, producto.getCategoria());
            ps.setInt(6, producto.getId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            logger.severe(e.getMessage());
        }

        return false;
    }

    public boolean eliminar(int id) {

        final String sql = "DELETE FROM productos WHERE id = ?";

        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            logger.severe(e.getMessage());
        }

        return false;
    }

    public Optional<Producto> buscarPorId(int id) {

        final String sql = "SELECT * FROM productos WHERE id = ?";

        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Producto producto = new Producto();
                    producto.setId(rs.getInt("id"));
                    producto.setNombre(rs.getString("nombre"));
                    producto.setDescripcion(rs.getString("descripcion"));
                    producto.setPrecio(rs.getDouble("precio"));
                    producto.setStock(rs.getInt("stock"));
                    producto.setCategoria(rs.getString("categoria"));
                    producto.setFechaCreacion(rs.getTimestamp("fecha_creacion").toLocalDateTime());

                    return Optional.of(producto);
                }
            }

        } catch (SQLException e) {
            logger.severe(e.getMessage());
        }

        return Optional.empty();
    }
}