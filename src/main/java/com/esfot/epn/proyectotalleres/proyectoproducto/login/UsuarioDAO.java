package com.esfot.epn.proyectotalleres.proyectoproducto.login;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UsuarioDAO {
    private final String sqlBuscar = "SELECT * FROM usuarios WHERE username = ?";
    private final String sqlInsertar = "INSERT INTO usuarios (username, password_hash, rol) VALUES (?, ?, ?)";

    public Usuario buscarPorUsuername (String username){
        try(Connection conn = new Conexionlogin().conectar();
            PreparedStatement ps = conn.prepareStatement(sqlBuscar)){
            ps.setString(1,username);
            ResultSet rs = ps.executeQuery();
            if (rs.next()){
                Usuario u = new Usuario();
                u.setUserId(rs.getInt("user_id"));
                u.setUsername(rs.getString("username"));
                u.setPasswordHash(rs.getString("password_hash"));
                u.setRol(rs.getString("rol"));
                return u;
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar un usuario: "+e.getMessage());
        }
        return null;
    }
    public boolean registrarUsuario(Usuario u){
        try(Connection conn = new Conexionlogin().conectar();
        PreparedStatement ps = conn.prepareStatement(sqlInsertar)){
            ps.setString(1,u.getUsername());
            ps.setString(2,u.getPasswordHash());
            ps.setString(3,u.getRol());

            int filasAfectadas = ps.executeUpdate();
            return  filasAfectadas > 0;

        } catch (SQLException e) {
            System.out.println("Error al registrar usuario: "+e.getMessage());
            return false;
        }
    }
}
