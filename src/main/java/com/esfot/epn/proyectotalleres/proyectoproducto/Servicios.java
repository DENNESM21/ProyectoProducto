package com.esfot.epn.proyectotalleres.proyectoproducto;

import com.esfot.epn.proyectotalleres.proyectoproducto.modelo.Crud;
import com.esfot.epn.proyectotalleres.proyectoproducto.modelo.ImpleCrud;
import com.esfot.epn.proyectotalleres.proyectoproducto.modelo.Producto;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;

import java.util.Map;

public class Servicios {
    private Crud implementacion = new ImpleCrud();
    public Map<Integer, Producto> seleccionarTodo(){
        return implementacion.seleccionarTodo();
    }
    public Producto buscar(String codigo){
        return implementacion.buscar(codigo);
    }
    public void insertar(Producto producto){
        implementacion.insertar(producto);
    }
    public void actualizar(Producto producto){
        implementacion.actualizar(producto);
    }
    public void eliminar(int id){
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("WARNING");
        alert.setHeaderText("¿Esta seguro que desea eliminar registro?");
        alert.setContentText("Esta accion no se puede deshacer");

        alert.showAndWait().ifPresent(response ->{
            if (response == ButtonType.OK){
                implementacion.eliminar(id);

            }
        });
    }
}
