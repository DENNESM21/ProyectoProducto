package com.esfot.epn.proyectotalleres.proyectoproducto.login;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import static java.lang.Class.forName;

public class Conexionlogin {

    private final String SERVIDOR = "jdbc:mysql://localhost:3306/sistema_autenticacion";
    private final String USUARIO = "root";
    private final String CLAVE = "admin123";

    public Connection conectar(){
        Connection conn = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(SERVIDOR,USUARIO,CLAVE);
            System.out.println("Conexion del login exitosa");
        }catch (ClassNotFoundException | SQLException e){
            System.out.println("Error en la conexion del login: "+e.getMessage());
        }
        return conn;
    }
}
