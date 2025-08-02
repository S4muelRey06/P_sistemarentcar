package org.example.sistemarentcar.clases;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

 public class Contrato implements Serializable {
     // Fechas como string para JSON
     private String fechaInicioStr;
     private String fechaFinStr;

     private Vehiculo vehiculo;
     private Cliente cliente;

     private String tipoSeguro;
     private double costoSeguro;

     private List<String> serviciosAdicionales;
     private double costoServicios;

     private String oficinaRecogida;
     private String oficinaEntrega;
     private String estadoTanque;

     private Pago pago;

     private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;

     // Getters para fechas reales
     public LocalDate getFechaInicio() {
         return LocalDate.parse(fechaInicioStr, FORMATTER);
     }

     public void setFechaInicio(LocalDate fechaInicio) {
         this.fechaInicioStr = fechaInicio.format(FORMATTER);
     }

     public LocalDate getFechaFin() {
         return LocalDate.parse(fechaFinStr, FORMATTER);
     }

     public void setFechaFin(LocalDate fechaFin) {
         this.fechaFinStr = fechaFin.format(FORMATTER);
     }

     // Getters y setters normales para los demás campos

     public Vehiculo getVehiculo() {
         return vehiculo;
     }

     public void setVehiculo(Vehiculo vehiculo) {
         this.vehiculo = vehiculo;
     }

     public Cliente getCliente() {
         return cliente;
     }

     public void setCliente(Cliente cliente) {
         this.cliente = cliente;
     }

     public String getTipoSeguro() {
         return tipoSeguro;
     }

     public void setTipoSeguro(String tipoSeguro) {
         this.tipoSeguro = tipoSeguro;
     }

     public double getCostoSeguro() {
         return costoSeguro;
     }

     public void setCostoSeguro(double costoSeguro) {
         this.costoSeguro = costoSeguro;
     }

     public List<String> getServiciosAdicionales() {
         return serviciosAdicionales;
     }

     public void setServiciosAdicionales(List<String> serviciosAdicionales) {
         this.serviciosAdicionales = serviciosAdicionales;
     }

     public double getCostoServicios() {
         return costoServicios;
     }

     public void setCostoServicios(double costoServicios) {
         this.costoServicios = costoServicios;
     }

     public String getOficinaRecogida() {
         return oficinaRecogida;
     }

     public void setOficinaRecogida(String oficinaRecogida) {
         this.oficinaRecogida = oficinaRecogida;
     }

     public String getOficinaEntrega() {
         return oficinaEntrega;
     }

     public void setOficinaEntrega(String oficinaEntrega) {
         this.oficinaEntrega = oficinaEntrega;
     }

     public String getEstadoTanque() {
         return estadoTanque;
     }

     public void setEstadoTanque(String estadoTanque) {
         this.estadoTanque = estadoTanque;
     }

     public Pago getPago() {
         return pago;
     }

     public void setPago(Pago pago) {
         this.pago = pago;
     }


     public boolean tienePago() {
         return pago != null && pago.getFechaPago() != null && pago.getMonto() > 0;
     }
     public Contrato(LocalDate fechaInicio, LocalDate fechaFin,
                     Vehiculo vehiculo, Cliente cliente, String tipoSeguro, double costoSeguro,
                     List<String> serviciosAdicionales, double costoServicios,
                     String oficinaRecogida, String oficinaEntrega, String estadoTanque) {
         this.fechaInicioStr = fechaInicio.format(FORMATTER);
         this.fechaFinStr = fechaFin.format(FORMATTER);
         this.vehiculo = vehiculo;
         this.cliente = cliente;
         this.tipoSeguro = tipoSeguro;
         this.costoSeguro = costoSeguro;
         this.serviciosAdicionales = serviciosAdicionales;
         this.costoServicios = costoServicios;
         this.oficinaRecogida = oficinaRecogida;
         this.oficinaEntrega = oficinaEntrega;
         this.estadoTanque = estadoTanque;
         this.pago = null;
     }
 }