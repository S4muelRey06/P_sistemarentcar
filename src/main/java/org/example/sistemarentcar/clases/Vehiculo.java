package org.example.sistemarentcar.clases;
import java.io.Serializable;

public class Vehiculo implements Serializable {
    private String tarjetaPropiedad;
    private int numSillas;
    private int numPuertas;
    private int kilometraje;
    private String transmision;
    private String color;
    private String placa;
    private String marca;
    private String modelo;
    private float precioDiario;
    private String tipo; // Van, Automóvil, Camioneta
    private String ciudad;
    private String pais;
    private String categoria; // Básico, Lujo
    private boolean disponible;
    public String getTarjetaPropiedad() {
        return tarjetaPropiedad;
    }

    public void setTarjetaPropiedad(String tarjetaPropiedad) {
        this.tarjetaPropiedad = tarjetaPropiedad;
    }

    public int getNumSillas() {
        return numSillas;
    }

    public void setNumSillas(int numSillas) {
        this.numSillas = numSillas;
    }

    public int getNumPuertas() {
        return numPuertas;
    }

    public void setNumPuertas(int numPuertas) {
        this.numPuertas = numPuertas;
    }

    public int getKilometraje() {
        return kilometraje;
    }

    public void setKilometraje(int kilometraje) {
        this.kilometraje = kilometraje;
    }

    public String getTransmision() {
        return transmision;
    }

    public void setTransmision(String transmision) {
        this.transmision = transmision;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public float getPrecioDiario() {
        return precioDiario;
    }

    public void setPrecioDiario(float precioDiario) {
        this.precioDiario = precioDiario;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }


    public Vehiculo() {}

    public Vehiculo(String tarjetaPropiedad, int numSillas, int numPuertas, int kilometraje,
                    String color, String placa, String marca, String modelo, float precioDiario,
                    String tipo, String ciudad, String pais, String categoria) {
        this.tarjetaPropiedad = tarjetaPropiedad;
        this.numSillas = numSillas;
        this.numPuertas = numPuertas;
        this.kilometraje = kilometraje;
        this.color = color;
        this.placa = placa;
        this.marca = marca;
        this.modelo = modelo;
        this.precioDiario = precioDiario;
        this.tipo = tipo;
        this.ciudad = ciudad;
        this.pais = pais;
        this.categoria = categoria;
        this.disponible = true;
    }

}