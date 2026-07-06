package com.esfot.epn.proyectotalleres.proyectoproducto;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("login.fxml"));
        // Al quitarle los números (320, 240), la ventana se abrirá del tamaño exacto que le diste en Scene Builder
        Scene scene = new Scene(fxmlLoader.load());

        stage.setTitle("login Dennes Molina - Sandy Tanicuchi");
        stage.setScene(scene);
        stage.show();
    }
}
