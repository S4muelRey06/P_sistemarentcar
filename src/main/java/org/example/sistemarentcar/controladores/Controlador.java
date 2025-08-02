package org.example.sistemarentcar.controladores;

import javafx.collections.FXCollections;
import javafx.collections.transformation.FilteredList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import org.example.sistemarentcar.JsonPersistencia;
//import org.example.sistemarentcar.RepositorioDatos;
import org.example.sistemarentcar.clases.Vehiculo;

import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.util.List;
import java.util.ResourceBundle;

public class Controlador implements Initializable {

    @FXML private Text Title;
    @FXML private Button botonBuscar;
    @FXML private ComboBox<String> ciudadDestino;
    @FXML private ComboBox<String> ciudadOrigen;
    @FXML private ComboBox<String> paisDestino;
    @FXML private ComboBox<String> paisOrigen;
    @FXML private ComboBox<String> sedeRecogida;
    @FXML private ComboBox<String> sedeDevolucion;
    @FXML private ComboBox<String> horaRecogida;
    @FXML private ComboBox<String> horaDevolucion;
    @FXML private DatePicker fechaRecogida;
    @FXML private DatePicker fechaDevolucion;

    private String ciudad1Seleccionada;
    private String ciudad2Seleccionada;
    private String pais1Seleccionada;
    private String pais2Seleccionada;
    private String sede1Seleccionada;
    private String sede2Seleccionada;
    private String fecha1Seleccionada;
    private String fecha2Seleccionada;
    private String hora1Seleccionada;
    private String hora2Seleccionada;
    private FilteredList<Vehiculo> carrosFiltrados;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        ciudadOrigen.setItems(RepositorioDatos.getCiudades());
        ciudadDestino.setItems(RepositorioDatos.getCiudades());
        paisOrigen.setItems(RepositorioDatos.getPaises());
        paisDestino.setItems(RepositorioDatos.getPaises());
        sedeRecogida.setItems(RepositorioDatos.getSedes());
        sedeDevolucion.setItems(RepositorioDatos.getSedes());
        horaRecogida.setItems(RepositorioDatos.getHorarios());
        horaDevolucion.setItems(RepositorioDatos.getHorarios());

        fechaRecogida.setDayCellFactory(picker -> new DateCell() {
            public void updateItem(LocalDate date, boolean empty) {
                super.updateItem(date, empty);
                if (date.isBefore(LocalDate.now())) {
                    setDisable(true);
                }
            }
        });

        fechaDevolucion.setDayCellFactory(picker -> new DateCell() {
            public void updateItem(LocalDate date, boolean empty) {
                super.updateItem(date, empty);
                if (date.isBefore(LocalDate.now())) {
                    setDisable(true);
                }
            }
        });
    }

    @FXML public void getciudadDestino(ActionEvent event) {
        ciudad2Seleccionada = ciudadDestino.getValue();
        System.out.println(ciudad2Seleccionada);
    }

    @FXML public void getciudadOrigen(ActionEvent event) {
        ciudad1Seleccionada = ciudadOrigen.getValue();
        System.out.println(ciudad1Seleccionada);
    }

    @FXML void getfechaDevolucion(ActionEvent event) {
        fecha2Seleccionada = String.valueOf(fechaDevolucion.getValue());
        System.out.println(fecha2Seleccionada);
    }

    @FXML void getfechaRecogida(ActionEvent event) {
        fecha1Seleccionada = String.valueOf(fechaRecogida.getValue());
        System.out.println(fecha1Seleccionada);
    }

    @FXML void gethoraDevolucion(ActionEvent event) {
        hora2Seleccionada = horaDevolucion.getValue();
        System.out.println(hora2Seleccionada);
    }

    @FXML void gethoraRecogida(ActionEvent event) {
        hora1Seleccionada = horaRecogida.getValue();
        System.out.println(hora1Seleccionada);
    }

    @FXML void getpaisDestino(ActionEvent event) {
        pais2Seleccionada = paisDestino.getValue();
        System.out.println(pais2Seleccionada);
    }

    @FXML void getpaisOrigen(ActionEvent event) {
        pais1Seleccionada = paisOrigen.getValue();
        System.out.println(pais1Seleccionada);
    }

    @FXML void getsedeDevolucion(ActionEvent event) {
        sede2Seleccionada = sedeDevolucion.getValue();
        System.out.println(sede2Seleccionada);
    }

    @FXML void getsedeRecogida(ActionEvent event) {
        sede1Seleccionada = sedeRecogida.getValue();
        System.out.println(sede1Seleccionada);
    }

    @FXML
    public void filtrarCarros(ActionEvent event) {
        if (ciudad1Seleccionada == null || ciudad2Seleccionada == null || sede1Seleccionada == null) {
            return;
        }

        List<Vehiculo> vehiculos = JsonPersistencia.leerVehiculos();
        carrosFiltrados = new FilteredList<>(FXCollections.observableArrayList(vehiculos), p -> true);

        carrosFiltrados.setPredicate(carro -> {
            boolean coincidenciaSede = carro.getCiudad().trim().equalsIgnoreCase(sede1Seleccionada);
            boolean coincidenciaOrigen = carro.getCiudad().trim().equalsIgnoreCase(ciudad1Seleccionada);
            boolean coincidenciaDestino = carro.getCiudad().trim().equalsIgnoreCase(ciudad2Seleccionada);
            return coincidenciaSede && coincidenciaOrigen && coincidenciaDestino;
        });

        mostrarResultados();
    }

    public void mostrarResultados() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/sistemarentcar/resultados.fxml"));
            Parent root = loader.load();
            ControladorResultados controlador = loader.getController();
            controlador.inicializarDatos(carrosFiltrados);
            Stage stage = new Stage();
            stage.setTitle("Resultados de búsqueda");
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
