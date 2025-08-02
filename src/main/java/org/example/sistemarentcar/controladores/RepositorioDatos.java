package org.example.sistemarentcar.controladores;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import org.example.sistemarentcar.clases.Vehiculo;

public class RepositorioDatos {

    public static ObservableList<String> getCiudades() {
        return FXCollections.observableArrayList(
                "Bogotá", "Medellín", "Cali", "Barranquilla", "Cartagena"
        );
    }

    public static ObservableList<String> getPaises() {
        return FXCollections.observableArrayList(
                "Colombia", "Perú", "Chile", "Argentina", "Ecuador"
        );
    }

    public static ObservableList<String> getSedes() {
        return FXCollections.observableArrayList(
                "Terminal", "Centro", "Aeropuerto", "Zona Norte"
        );
    }

    public static ObservableList<String> getHorarios() {
        return FXCollections.observableArrayList(
                "08:00", "10:00", "12:00", "14:00", "16:00", "18:00", "20:00"
        );
    }

    // Lista de carros que puede ser filtrada en Controlador.java
    public static ObservableList<Vehiculo> carros = FXCollections.observableArrayList(
            new Vehiculo("12345", 5, 4, 25000, "Rojo", "ABC123", "Mazda", "CX-5", 150000,
                    "Camioneta", "Bogotá", "Colombia", "Básico"),
            new Vehiculo("67890", 4, 2, 10000, "Azul", "DEF456", "Chevrolet", "Sail", 100000,
                    "Automóvil", "Medellín", "Colombia", "Lujo"),
            new Vehiculo("54321", 7, 5, 40000, "Negro", "GHI789", "Toyota", "Avanza", 180000,
                    "Van", "Cali", "Colombia", "Básico")
    );
}