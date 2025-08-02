package org.example.sistemarentcar.controladores;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MenuController {

    public void abrirRegistro(ActionEvent event) {
        // Usamos el nombre correcto del archivo FXML que tienes en tu carpeta
        cargarVentana("/org/example/sistemarentcar/registrar_cliente_simple.fxml", "Registrar Cliente");
    }

    public void abrirLogin(ActionEvent event) {
        cargarVentana("/org/example/sistemarentcar/iniciar_sesion.fxml", "Iniciar Sesión");
    }

    private void cargarVentana(String rutaFXML, String titulo) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(rutaFXML));
            if (loader.getLocation() == null) {
                throw new IllegalStateException("No se encontró el archivo FXML: " + rutaFXML);
            }
            Parent root = loader.load();
            Stage stage = new Stage();
            stage.setTitle(titulo);
            stage.setScene(new Scene(root));
            stage.show();
        } catch (Exception e) {
            System.err.println("Error al cargar: " + rutaFXML);
            e.printStackTrace();
        }
    }
}