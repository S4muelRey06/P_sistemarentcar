package org.example.sistemarentcar.controladores;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MenuUsuarioController {

    public void buscarVehiculos(ActionEvent event) {
        abrirVentana("/org/example/sistemarentcar/busqueda.fxml", "Buscar Vehículos");
    }
    public void realizarPago(ActionEvent event) {
        abrirVentana("/org/example/sistemarentcar/RegistrarPago.fxml", "Realizar Pago");
    }
    public void aplicarPreferencial(ActionEvent event) {
        abrirVentana("/org/example/sistemarentcar/preferenciales.fxml", "Aplicar a preferencial");
    }

    public void cerrarSesion(ActionEvent event) {
        cerrarYVolverAlInicio();
    }

    private void abrirVentana(String ruta, String titulo) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(ruta));
            Parent root = loader.load();
            Stage stage = new Stage();
            stage.setTitle(titulo);
            stage.setScene(new Scene(root));
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void cerrarYVolverAlInicio() {
        Stage stage = (Stage) javafx.stage.Window.getWindows().filtered(w -> w.isShowing()).get(0);
        stage.close();
        abrirVentana("/org/example/sistemarentcar/menu.fxml", "Menú principal");
    }
}
