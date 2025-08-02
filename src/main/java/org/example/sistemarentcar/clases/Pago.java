package org.example.sistemarentcar.clases;

import java.io.Serializable;
import java.util.Date;

public class Pago implements Serializable {
    private Date fechaPago;
    private double monto;
    private String tipoTarjeta;
    private String franquicia;
    private String numeroTarjeta;
    private String nombreEnTarjeta;
    private int mesVencimiento;
    private int anioVencimiento;
    private String codigoCVV;
    private int numCuotas;

    public Pago() {}

    public Pago(Date fechaPago, double monto, String tipoTarjeta, String franquicia, String numeroTarjeta,
                String nombreEnTarjeta, int mesVencimiento, int anioVencimiento,
                String codigoCVV, int numCuotas) {
        this.fechaPago = fechaPago;
        this.monto = monto;
        this.tipoTarjeta = tipoTarjeta;
        this.franquicia = franquicia;
        this.numeroTarjeta = numeroTarjeta;
        this.nombreEnTarjeta = nombreEnTarjeta;
        this.mesVencimiento = mesVencimiento;
        this.anioVencimiento = anioVencimiento;
        this.codigoCVV = codigoCVV;
        this.numCuotas = numCuotas;
    }
    public Date getFechaPago() {
        return fechaPago;
    }

    public void setFechaPago(Date fechaPago) {
        this.fechaPago = fechaPago;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }

    public String getTipoTarjeta() {
        return tipoTarjeta;
    }

    public void setTipoTarjeta(String tipoTarjeta) {
        this.tipoTarjeta = tipoTarjeta;
    }

    public String getFranquicia() {
        return franquicia;
    }

    public void setFranquicia(String franquicia) {
        this.franquicia = franquicia;
    }

    public String getNumeroTarjeta() {
        return numeroTarjeta;
    }

    public void setNumeroTarjeta(String numeroTarjeta) {
        this.numeroTarjeta = numeroTarjeta;
    }

    public String getNombreEnTarjeta() {
        return nombreEnTarjeta;
    }

    public void setNombreEnTarjeta(String nombreEnTarjeta) {
        this.nombreEnTarjeta = nombreEnTarjeta;
    }

    public int getMesVencimiento() {
        return mesVencimiento;
    }

    public void setMesVencimiento(int mesVencimiento) {
        this.mesVencimiento = mesVencimiento;
    }

    public int getAnioVencimiento() {
        return anioVencimiento;
    }

    public void setAnioVencimiento(int anioVencimiento) {
        this.anioVencimiento = anioVencimiento;
    }

    public String getCodigoCVV() {
        return codigoCVV;
    }

    public void setCodigoCVV(String codigoCVV) {
        this.codigoCVV = codigoCVV;
    }

    public int getNumCuotas() {
        return numCuotas;
    }

    public void setNumCuotas(int numCuotas) {
        this.numCuotas = numCuotas;
    }


}
