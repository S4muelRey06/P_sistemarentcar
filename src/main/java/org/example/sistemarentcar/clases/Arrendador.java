package org.example.sistemarentcar.clases;

import java.util.ArrayList;
import java.util.List;

public class Arrendador extends Cuenta {
    private List<Vehiculo> vehiculos;

    public Arrendador() {
        super();
        this.vehiculos = new ArrayList<>();
        this.rol = "arrendador";
    }

    public Arrendador(String nombreUsuario, String contrasena, String nombre, String apellido, int edad,
                      String direccion, String telefono, String correo, String tipoIdentificacion, String numeroIdentificacion) {
        super(nombreUsuario, contrasena, nombre, apellido, edad, direccion, telefono, correo,
                tipoIdentificacion, numeroIdentificacion, "arrendador"); // ← parámetro adicional
        this.vehiculos = new ArrayList<>();
    }

    public void agregarVehiculo(Vehiculo v) {
        vehiculos.add(v);
    }

    public List<Vehiculo> getVehiculos() {
        return vehiculos;
    }
}
