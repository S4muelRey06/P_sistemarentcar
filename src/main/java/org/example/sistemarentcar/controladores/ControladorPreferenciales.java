package org.example.sistemarentcar.controladores;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.TextFieldListCell;
import javafx.event.ActionEvent;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.text.Text;
import org.example.sistemarentcar.clases.Cliente;
import org.example.sistemarentcar.clases.Contrato;
import org.example.sistemarentcar.JsonPersistencia;

import java.util.List;

public class ControladorPreferenciales {

    @FXML
    private Button botonPreferencial;

    @FXML
    private Text labelSeleccionado;

    @FXML
    private ListView<Cliente> listaClientes;
    @FXML
    public void initialize() {
        inicializarDatos();
    }
    private Cliente clienteSeleccionado;
    private long cantidadContratos;

    public void inicializarDatos() {
        List<Cliente> clientes = JsonPersistencia.leerClientes();
        List<Contrato> contratos = JsonPersistencia.leerContratos();
        listaClientes.getItems().addAll(clientes);

        listaClientes.setCellFactory(lv -> new ListCell<>() {
            @Override
            protected void updateItem(Cliente cliente, boolean empty) {
                super.updateItem(cliente, empty);
                if (empty || cliente == null) {
                    setText(null);
                } else {
                    setText("Cuenta: " + cliente.getNombreCuenta() + " | Correo: " + cliente.getCorreo());
                }
            }
        });

        listaClientes.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                clienteSeleccionado = newVal;

                cantidadContratos = contratos.stream()
                        .filter(c -> c.getCliente().getNombreCuenta().equals(clienteSeleccionado.getNombreCuenta()))
                        .count();

                labelSeleccionado.setText("Arriendos Totales del cliente: " + cantidadContratos);
            }
        });
    }

    @FXML
    void confirmarCambio(ActionEvent event) {
        if (clienteSeleccionado == null) {
            mostrarAlerta(AlertType.WARNING, "Ningún cliente seleccionado", "Selecciona un cliente antes de continuar.");
            return;
        }

        if (cantidadContratos < 4) {
            mostrarAlerta(AlertType.WARNING, "Cantidad Insuficiente", "Este cliente no cumple los requisitos para ser preferencial.");
        } else {
            clienteSeleccionado.setEsPreferencial(true);
            JsonPersistencia.actualizarCliente(clienteSeleccionado); // este método debe actualizar el archivo
            labelSeleccionado.setText("Este cliente ahora es preferencial!");
            mostrarAlerta(AlertType.INFORMATION, "Cambio aplicado", "El cliente ahora es preferencial.");
        }
    }

    private void mostrarAlerta(AlertType tipo, String titulo, String mensaje) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}



