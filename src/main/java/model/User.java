package model;

import java.time.LocalDateTime;
import java.util.Objects;

public class User {

    private int id;
    private String nombre;
    private String password;
    private LocalDateTime fechaCreacion;

    public User() {
    }

    /**
     * Constructor para registrar un nuevo usuario.
     * El id y la fecha de creación serán generados por la base de datos.
     */
    public User(String nombre, String password) {
        this.nombre = nombre;
        this.password = password;
    }

    /**
     * Constructor para un usuario autenticado o consultado
     * cuando no es necesario exponer la contraseña.
     */
    public User(int id,
                String nombre,
                LocalDateTime fechaCreacion) {

        this(id, nombre, null, fechaCreacion);
    }

    /**
     * Constructor completo.
     */
    public User(int id,
                String nombre,
                String password,
                LocalDateTime fechaCreacion) {

        this.id = id;
        this.nombre = nombre;
        this.password = password;
        this.fechaCreacion = fechaCreacion;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", fechaCreacion=" + fechaCreacion +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof User user)) return false;
        return id == user.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}