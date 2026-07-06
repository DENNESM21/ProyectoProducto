package com.esfot.epn.proyectotalleres.proyectoproducto;

import com.esfot.epn.proyectotalleres.proyectoproducto.modelo.Producto;
import com.esfot.epn.proyectotalleres.proyectoproducto.modelo.ImpleCrud;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import java.util.Map;

public class VentanaController {

    @FXML private TextField txtCodigo;
    @FXML private TextField txtProducto;
    @FXML private TextField txtPrecio;
    @FXML private Button btnBuscar;
    @FXML private Button btnInsertar;
    @FXML private Button btnModificar;
    @FXML private Button btnMostrar;
    @FXML private Button btnEliminar;

    @FXML private TableView<Producto> tblProductos;
    @FXML private TableColumn<Producto, Integer> colId;
    @FXML private TableColumn<Producto, String> colCodigo;
    @FXML private TableColumn<Producto, String> colProducto;
    @FXML private TableColumn<Producto, Double> colPrecio;

    // Tus variables tal y como las querías mantener
    private ImpleCrud servicio;
    private ObservableList<Producto> listaProductos = FXCollections.observableArrayList();

    // Llamamos a la capa intermedia para los botones
    private Servicios serviciosCapa = new Servicios();

    @FXML
    public void initialize() {
        this.servicio = new ImpleCrud();

        this.colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        this.colCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        this.colProducto.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        this.colPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));

        obtenerRegistrosTabla();
    }

    // --- AQUÍ VAN LOS MÉTODOS QUE ME MOSTRASTE ---
    @FXML
    void buscar(ActionEvent event) {
        String codigoBuscado = txtCodigo.getText();
        Producto p = serviciosCapa.buscar(codigoBuscado);
        if (p != null) {
            txtProducto.setText(p.getNombre());
            txtPrecio.setText(String.valueOf(p.getPrecio()));
        } else {
            System.out.println("Producto no encontrado.");
        }
    }

    @FXML
    void Insertar(ActionEvent event) {
        String codigo = txtCodigo.getText();
        String nombre = txtProducto.getText();
        double precio = Double.parseDouble(txtPrecio.getText());

        Producto p = new Producto(0, codigo, nombre, precio);
        serviciosCapa.insertar(p);
        obtenerRegistrosTabla();
    }

    @FXML
    void modificar(ActionEvent event) {
        String codigo = txtCodigo.getText();
        String nombre = txtProducto.getText();
        double precio = Double.parseDouble(txtPrecio.getText());

        Producto p = new Producto(0, codigo, nombre, precio);
        serviciosCapa.actualizar(p);
        obtenerRegistrosTabla();
    }

    @FXML
    void mostrar(ActionEvent event) {
        obtenerRegistrosTabla();
    }

    @FXML
    void eliminar(ActionEvent event) {
        String codigo = txtCodigo.getText();
        Producto p = serviciosCapa.buscar(codigo);

        if (p != null) {
            serviciosCapa.eliminar(p.getId());
            obtenerRegistrosTabla();
        } else {
            System.out.println("No se encontró el producto para eliminar.");
        }
    }

    public void obtenerRegistrosTabla() {
        listaProductos.clear();
        Map<Integer, Producto> mapa = servicio.seleccionarTodo();
        listaProductos.addAll(mapa.values());
        tblProductos.setItems(listaProductos);
        limpiarCampos();
    }

    private void limpiarCampos() {
        txtCodigo.clear();
        txtProducto.clear();
        txtPrecio.clear();
    }
}