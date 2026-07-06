package com.esfot.epn.proyectotalleres.proyectoproducto;

import com.esfot.epn.proyectotalleres.proyectoproducto.login.Usuario;
import com.esfot.epn.proyectotalleres.proyectoproducto.login.UsuarioDAO;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;


public class LoginController {
    @FXML
    private TextField txtUsuario;
    @FXML
    private PasswordField txtPassword;
    @FXML
    private ComboBox<String> cmbRol;

    private UsuarioDAO usuarioDAO = new UsuarioDAO();

    @FXML
    public void initialize(){
        cmbRol.setItems(FXCollections.observableArrayList("Administrador","Cliente"));
    }
    @FXML
    public void inicio(){
        String username = txtUsuario.getText().trim();
        String passwordPlana = txtPassword.getText().trim();
        String rolSeleccionada = cmbRol.getValue();
        if (username.isEmpty() || passwordPlana.isEmpty() || rolSeleccionada == null ){
            mostrarAlerta("Campos Incompletos ","Complete todos los datos para el registro.", Alert.AlertType.WARNING);
            return;
        }
        String passwordHash = Seguridad.generarHash(passwordPlana);

        Usuario nuevoUsuario = new Usuario();
        nuevoUsuario.setUsername(username);
        nuevoUsuario.setPasswordHash(passwordHash);
        nuevoUsuario.setRol(rolSeleccionada);

        boolean exito = usuarioDAO.registrarUsuario(nuevoUsuario);

        if (exito){
            mostrarAlerta("Registro Exitoso", "El usuario ha sido registrado. ¡Solo el hash se guardó en la BD![cite: 1]", Alert.AlertType.INFORMATION);
        limpiarCampos();
        }else{
            mostrarAlerta("Error","No se pudo registrar. Verifique si el usuario ya existe.", Alert.AlertType.ERROR);

        }
    }
    public void registro(){
        String username = txtUsuario.getText().trim();
        String passwordPlana = txtPassword.getText().trim();
        String rolSeleccionado = cmbRol.getValue();

        if (username.isEmpty()|| passwordPlana.isEmpty() || rolSeleccionado == null){
         mostrarAlerta("Campos incompletos ","Complete todos los campos para el registro.", Alert.AlertType.WARNING);
         return;
        }
        String passwordHash = Seguridad.generarHash(passwordPlana);
        Usuario nuevoUsuario = new Usuario();
        nuevoUsuario.setUsername(username);
        nuevoUsuario.setPasswordHash(passwordHash);
        nuevoUsuario.setRol(rolSeleccionado);

        boolean exito = usuarioDAO.registrarUsuario(nuevoUsuario);
        if (exito){
            mostrarAlerta("Registro Exitoso", "El usuario ha sido registrado. ¡Solo el hash se guardó en la BD![cite: 1]", Alert.AlertType.INFORMATION);
            limpiarCampos();
        }else{
            mostrarAlerta("Error", "No se pudo registrar. Verifique si el usuario ya existe.", Alert.AlertType.ERROR);
        }


    }
    private void limpiarCampos(){
        txtUsuario.clear();
        txtPassword.clear();
        cmbRol.setValue(null);
    }
    private void mostrarAlerta(String titulo, String mensaje, Alert.AlertType tipo) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }

}
