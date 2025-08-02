package org.example.sistemarentcar.controladores;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.event.ActionEvent;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import org.example.sistemarentcar.JsonPersistencia;
import org.example.sistemarentcar.clases.Cliente;

import java.util.List;

public class RegistrarClienteController {

    @FXML private TextField tf_nombre;
    @FXML private TextField tf_apellido;
    @FXML private ComboBox<String> cb_tipo_doc;
    @FXML private TextField tf_documento;
    @FXML private TextField tf_correo;
    @FXML private TextField tf_usuario;
    @FXML private TextField tf_contrasena;

    @FXML
    public void initialize() {
        cb_tipo_doc.getItems().addAll("CC", "TI", "CE", "PAS");
    }

    @FXML
    private void registrarCliente(ActionEvent event) {
        String nombre = tf_nombre.getText();
        String apellido = tf_apellido.getText();
        String tipoDoc = cb_tipo_doc.getValue();
        String documento = tf_documento.getText();
        String correo = tf_correo.getText().toLowerCase();
        String usuario = tf_usuario.getText().toLowerCase();
        String contrasena = tf_contrasena.getText();

        if (nombre.isEmpty() || apellido.isEmpty() || tipoDoc == null || documento.isEmpty() ||
                correo.isEmpty() || usuario.isEmpty() || contrasena.isEmpty()) {
            mostrarAlerta("Error", "Todos los campos son obligatorios.");
            return;
        }

        List<Cliente> clientes = JsonPersistencia.leerClientes();
        boolean existe = clientes.stream().anyMatch(c ->
                c.getCorreo().equalsIgnoreCase(correo) ||
                        c.getNombreCuenta().equalsIgnoreCase(usuario));

        if (existe) {
            mostrarAlerta("Error", "Ya existe un cliente con ese usuario o correo.");
            return;
        }

        Cliente nuevo = new Cliente();
        nuevo.setNombre(nombre);
        nuevo.setApellido(apellido);
        nuevo.setTipoIdentificacion(tipoDoc);
        nuevo.setNumeroIdentificacion(documento);
        nuevo.setCorreo(correo);
        nuevo.setNombreCuenta(usuario);
        nuevo.setContrasena(contrasena);
        nuevo.setRol("empleado");
        nuevo.setEstadoEvaluacion("aprobado");

        JsonPersistencia.guardarObjeto(nuevo);
        mostrarAlerta("Éxito", "Cliente registrado correctamente.");
    }

    private void mostrarAlerta(String titulo, String mensaje) {
        Alert alerta = new Alert(AlertType.INFORMATION);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}
