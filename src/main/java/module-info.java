module com.esfot.epn.proyectotalleres.proyectoproducto {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires mysql.connector.j;
    requires jbcrypt;

    opens com.esfot.epn.proyectotalleres.proyectoproducto to javafx.fxml;


    opens com.esfot.epn.proyectotalleres.proyectoproducto.modelo to javafx.base;


    exports com.esfot.epn.proyectotalleres.proyectoproducto;
    exports com.esfot.epn.proyectotalleres.proyectoproducto.modelo;
}