package com.esfot.epn.proyectotalleres.proyectoproducto.modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

public class ImpleCrud implements Crud {

    @Override
    public Map<Integer, Producto> seleccionarTodo() {
        Map<Integer, Producto> mapaProductos = new HashMap<>();
        String sql = "SELECT * FROM producto";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Producto p = new Producto(
                        rs.getInt("id"),
                        rs.getString("codigo"),
                        rs.getString("nombre"),
                        rs.getDouble("precio")
                );
                // Agregamos al mapa usando el ID de la base de datos como llave
                mapaProductos.put(p.getId(), p);
            }

        } catch (SQLException e) {
            System.out.println("Error en seleccionarTodo: " + e.getMessage());
        }
        return mapaProductos;
    }

    @Override
    public Producto buscar(String codigo) {
        String sql = "SELECT * FROM producto WHERE codigo = ?";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, codigo);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Producto(
                            rs.getInt("id"),
                            rs.getString("codigo"),
                            rs.getString("nombre"),
                            rs.getDouble("precio")
                    );
                }
            }
        } catch (SQLException e) {
            System.out.println("Error en buscar: " + e.getMessage());
        }
        return null; // Retorna null si no lo encuentra
    }

    @Override
    public void insertar(Producto producto) {
        String sql = "INSERT INTO producto (codigo, nombre, precio) VALUES (?, ?, ?)";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, producto.getCodigo());
            ps.setString(2, producto.getNombre());
            ps.setDouble(3, producto.getPrecio());

            ps.executeUpdate();
            System.out.println("Base de Datos: Producto insertado con éxito.");

        } catch (SQLException e) {
            System.out.println("Error en insertar: " + e.getMessage());
        }
    }

    @Override
    public void actualizar(Producto producto) {
        String sql = "UPDATE producto SET nombre = ?, precio = ? WHERE codigo = ?";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, producto.getNombre());
            ps.setDouble(2, producto.getPrecio());
            ps.setString(3, producto.getCodigo());

            ps.executeUpdate();
            System.out.println("Base de Datos: Producto actualizado con éxito.");

        } catch (SQLException e) {
            System.out.println("Error en actualizar: " + e.getMessage());
        }
    }

    @Override
    public void eliminar(int id) {
        String sql = "DELETE FROM producto WHERE id = ?";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Base de Datos: Producto eliminado con éxito.");

        } catch (SQLException e) {
            System.out.println("Error en eliminar: " + e.getMessage());
        }
    }
}