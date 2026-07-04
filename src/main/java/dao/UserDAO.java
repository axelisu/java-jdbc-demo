package dao;

import model.User;
import util.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Logger;

public class UserDAO {

    private final Logger logger = Logger.getLogger(UserDAO.class.getName());

    public User login(String nombre, String password) {

        final String sql = "SELECT * FROM users WHERE nombre = ? AND password = ?";

        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, nombre);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new User(
                            rs.getInt("id"),
                            rs.getString("nombre"),
                            rs.getTimestamp("fecha_creacion").toLocalDateTime()
                    );
                }
            }

        } catch (SQLException e) {
            logger.severe(e.getMessage());
        }

        return null;
    }

}