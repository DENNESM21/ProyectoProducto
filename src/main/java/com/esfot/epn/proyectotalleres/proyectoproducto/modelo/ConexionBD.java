package com.esfot.epn.proyectotalleres.proyectoproducto.modelo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {
    private static final String SERVIDOR = "localhost";
    private static final String PUERTO = "3306";
    private static final String BD = "sistema_actenticacion";
    private static final String USUARIO = "root";
    private static final String PASSWORD = "admin123";

    private static final String URL = "jdbc:mysql://" + SERVIDOR + ":" + PUERTO + "/" + BD
            + "?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";

    public static Connection conectar() {
        Connection conn = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(URL, USUARIO, PASSWORD);
            System.out.println("¡Conectado con éxito a MySQL (Base de datos: sistema_actenticacion)!");
        } catch (ClassNotFoundException e) {
            System.out.println("Driver de MySQL no encontrado: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("Error al conectar a MySQL: " + e.getMessage());
        }
        return conn;
    }
}