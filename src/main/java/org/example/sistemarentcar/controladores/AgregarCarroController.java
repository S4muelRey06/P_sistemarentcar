package org.example.sistemarentcar.controladores;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import org.example.sistemarentcar.JsonPersistencia;
import org.example.sistemarentcar.clases.Vehiculo;

import java.util.List;

public class AgregarCarroController {

    @FXML private TextField tfMarca;
    @FXML private TextField tfModelo;
    @FXML private TextField tfAnio;
    @FXML private TextField tfPlaca;
    @FXML private TextField tfColor;
    @FXML private TextField tfPrecio;
    @FXML private ComboBox<String> cbEstado;

    private final JsonPersistencia persistencia = new JsonPersistencia();

    @FXML
    public void initialize() {
        cbEstado.getItems().addAll("Disponible", "Mantenimiento", "No disponible");
    }

    @FXML
    public void guardarVehiculo() {
        try {
            // Lectura y validación de campos
            String marca = tfMarca.getText().trim();
            String modelo = tfModelo.getText().trim();
            String placa = tfPlaca.getText().trim();
            String color = tfColor.getText().trim();
            String estado = cbEstado.getValue();
            String anioStr = tfAnio.getText().trim();
            String precioStr = tfPrecio.getText().trim();

            if (marca.isEmpty() || modelo.isEmpty() || placa.isEmpty() || color.isEmpty()
                    || estado == null || anioStr.isEmpty() || precioStr.isEmpty()) {
                mostrarAlerta(Alert.AlertType.ERROR, "Campos incompletos", "Por favor llena todos los campos.");
                return;
            }

            int anio;
            float precio;
            try {
                anio = Integer.parseInt(anioStr);
                precio = Float.parseFloat(precioStr);
                if (anio < 1950 || anio > 2100 || precio <= 0) {
                    mostrarAlerta(Alert.AlertType.ERROR, "Valores inválidos", "Año o precio no válidos.");
                    return;
                }
            } catch (NumberFormatException e) {
                mostrarAlerta(Alert.AlertType.ERROR, "Formato inválido", "Año y precio deben ser numéricos.");
                return;
            }

            List<Vehiculo> vehiculos = JsonPersistencia.leerVehiculos();

            for (Vehiculo v : vehiculos) {
                if (v.getPlaca().equalsIgnoreCase(placa)) {
                    mostrarAlerta(Alert.AlertType.ERROR, "Vehículo duplicado", "Ya existe un vehículo con esa placa.");
                    return;
                }
            }

            Vehiculo nuevo = new Vehiculo(
                    "TP-" + placa,
                    4, 4, 0, // sillas, puertas, km
                    color, placa, marca, modelo,
                    precio,
                    "Automóvil", "Bogotá", "Colombia", "Básico"
            );

            if (estado.equalsIgnoreCase("Disponible")) {
                nuevo.setDisponible(true);
            } else {
                nuevo.setDisponible(false);
            }

            vehiculos.add(nuevo);
            JsonPersistencia.guardarObjeto(nuevo);

            mostrarAlerta(Alert.AlertType.INFORMATION, "Éxito", "Vehículo guardado correctamente.");
            limpiarFormulario();

        } catch (Exception e) {
            e.printStackTrace();
            mostrarAlerta(Alert.AlertType.ERROR, "Error inesperado", "No se pudo guardar el vehículo.");
        }
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alert = new Alert(tipo);
        alert.setTitle("Agregar Vehículo");
        alert.setHeaderText(titulo);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    private void limpiarFormulario() {
        tfMarca.clear();
        tfModelo.clear();
        tfAnio.clear();
        tfPlaca.clear();
        tfColor.clear();
        tfPrecio.clear();
        cbEstado.setValue(null);
    }
}
