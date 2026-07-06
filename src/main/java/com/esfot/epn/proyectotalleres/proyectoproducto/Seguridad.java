package com.esfot.epn.proyectotalleres.proyectoproducto;

import org.mindrot.jbcrypt.BCrypt;

public class Seguridad {
    public static String generarHash(String passwordPlana){
        String cifrado = BCrypt.hashpw(passwordPlana,BCrypt.gensalt());
        return cifrado;
    }
    public static boolean validarPassword(String passwordPlana, String passHash) {
        return BCrypt.checkpw(passwordPlana, passHash);
    }
    public static void main(String[] args){
    Seguridad.generarHash("admin");
    }
}
