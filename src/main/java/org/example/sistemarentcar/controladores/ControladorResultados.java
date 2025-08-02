package org.example.sistemarentcar.controladores;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import org.example.sistemarentcar.clases.Vehiculo;

public class ControladorResultados {

    @FXML
    private Button botonArrendar;

    @FXML
    private Text labelSeleccionado;

    @FXML
    private ListView<Vehiculo> listaFiltrada;

    private Vehiculo carroSeleccionado;
    private Vehiculo carroArrendado;

    // Recibe la lista filtrada desde el controlador anterior y la muestra
    public void inicializarDatos(java.util.List<Vehiculo> listaCarros) {
        listaFiltrada.getItems().addAll(listaCarros);

        listaFiltrada.setCellFactory(lv -> new ListCell<>() {
            @Override
            protected void updateItem(Vehiculo carro, boolean empty) {
                super.updateItem(carro, empty);
                if (empty || carro == null) {
                    setText(null);
                } else {
                    setText(carro.getMarca() + " " + carro.getModelo() +
                            " (" + carro.getColor() + ") - " +
                            carro.getCiudad());
                }
            }
        });

        listaFiltrada.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            carroSeleccionado = newVal;
            if (newVal != null) {
                labelSeleccionado.setText("Vehículo Seleccionado: " +
                        newVal.getMarca() + " " +
                        newVal.getModelo() + " " +
                        newVal.getColor() + " " +
                        newVal.getCiudad());
            }
        });
    }

    @FXML
    void confirmarArrendar(ActionEvent event) {
        if (carroSeleccionado != null) {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/sistemarentcar/realizar_contrato.fxml"));
                Parent root = loader.load();

                // Accede al controlador de realizar contrato y le pasa el vehículo
                ControllerRealizarContrato contratoController = loader.getController();
                contratoController.setVehiculo(carroSeleccionado);

                Stage stage = new Stage();
                stage.setTitle("Contrato");
                stage.setScene(new Scene(root));
                stage.show();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
