package org.example.sistemarentcar.controladores;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import org.example.sistemarentcar.ClienteServicio;
import org.example.sistemarentcar.JsonPersistencia;
import org.example.sistemarentcar.clases.*;
import org.example.sistemarentcar.excepciones.FechaInvalidaException;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

public class ControllerRealizarContrato {

    private Vehiculo vehiculo;
    private Cliente cliente;

    public void setVehiculo(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
        cargarDatosVehiculo();
        String usuarioCliente = SesionCliente.getClienteUsuario();
        this.cliente = ClienteServicio.buscarPorUsuario(usuarioCliente);
        if (this.cliente == null) {
            mostrarError("No se pudo cargar la información del cliente.");
        } else {
            System.out.println("Cliente encontrado: " + cliente.getNombreCuenta());
        }
    }

    private void cargarDatosVehiculo() {
        tfMarca.setText(vehiculo.getMarca());
        tfModelo.setText(vehiculo.getModelo());
        tfPlaca.setText(vehiculo.getPlaca());
        tfTipoVehiculo.setText(vehiculo.getTipo());
        tfTransmision.setText(vehiculo.getTransmision());
        tfKilometraje.setText(vehiculo.getKilometraje() + " km");
        tfCantidadDePuertas.setText(String.valueOf(vehiculo.getNumPuertas()));
        tfPrecioPorDia.setText(String.valueOf(vehiculo.getPrecioDiario()));
    }



    @FXML
    private Button btnRealizarContrato;

    @FXML
    private CheckBox cbConductorAdicional;

    @FXML
    private CheckBox cbGPS;

    @FXML
    private CheckBox cbMaletero;

    @FXML
    private CheckBox cbSillaBebe;

    @FXML
    private DatePicker dtFechaEntrega;

    @FXML
    private DatePicker dtFechaInicio;

    @FXML
    private RadioButton rbSeguroRuedas;

    @FXML
    private RadioButton rbSeguroTodoRiesgo;

    @FXML
    private RadioButton rbSeguroVidrios;

    @FXML
    private RadioButton rbSinSeguro;

    @FXML
    private RadioButton rbTanqueVacio;

    @FXML
    private RadioButton rbTanquelleno;

    @FXML
    private TextField tfCantidadDePuertas;

    @FXML
    private TextField tfHEntrega;

    @FXML
    private TextField tfHInicio;

    @FXML
    private TextField tfKilometraje;

    @FXML
    private TextField tfMarca;

    @FXML
    private TextField tfModelo;

    @FXML
    private TextField tfPlaca;

    @FXML
    private TextField tfPrecioPorDia;

    @FXML
    private TextField tfSedeDevolucion;

    @FXML
    private TextField tfSedeRecogida;

    @FXML
    private TextField tfTipoVehiculo;

    @FXML
    private TextField tfTransmision;

    @FXML
    private TextField tfUbiDestino;

    @FXML
    private TextField tfUbiOrigen;

    @FXML
    void OnActionGPS(ActionEvent event) {

    }

    @FXML
    void OnActionSeguroVIdrios(ActionEvent event) {

    }

    @FXML
    void OnActionTanquelleno(ActionEvent event) {

    }

    @FXML
    void onAction(ActionEvent event) {

    }

    @FXML
    void onActionMaletero(ActionEvent event) {

    }

    @FXML
    void onActionSeguroRuedas(ActionEvent event) {

    }

    @FXML
    void onActionSillaBebe(ActionEvent event) {

    }

    @FXML
    void onActionSinSeguro(ActionEvent event) {

    }

    @FXML
    void onActionTanqueVacio(ActionEvent event) {

    }

    @FXML
    void onClickRealizarContrato(MouseEvent event) {
        try {
            // 1. Validar selección de seguro
            if (!(rbSeguroRuedas.isSelected() || rbSeguroTodoRiesgo.isSelected() ||
                    rbSeguroVidrios.isSelected() || rbSinSeguro.isSelected())) {
                throw new FechaInvalidaException("Debes seleccionar un tipo de seguro.");
            }

            // 2. Validar selección de tanque
            if (!(rbTanquelleno.isSelected() || rbTanqueVacio.isSelected())) {
                throw new FechaInvalidaException("Debes seleccionar una política de tanque.");
            }

            // 3. Fechas y días de alquiler
            LocalDate fechaInicio = dtFechaInicio.getValue();
            LocalDate fechaFin = dtFechaEntrega.getValue();

            long dias = ChronoUnit.DAYS.between(fechaInicio, fechaFin);
            if (dias <= 0) {
                throw new FechaInvalidaException("La fecha de entrega debe ser posterior a la de inicio.");
            }


            // 4. Precio base y recargos por tipo/categoría
            double precioPorDia = Double.parseDouble(tfPrecioPorDia.getText());

            double porcentajeTipo = 0;
            String tipo = tfTipoVehiculo.getText().toLowerCase();
            if (tipo.equals("van")) {
                porcentajeTipo = Seguros.VAN;
            } else if (tipo.equals("camioneta")) {
                porcentajeTipo = Seguros.CAMIONETA;
            }

            double porcentajeCategoria = 0;
            String categoria = tfModelo.getText().toLowerCase(); // o tfCategoria si tienes ese campo
            if (categoria.equals("lujo")) {
                porcentajeCategoria = Seguros.DE_LUJO;
            }

            double costoBase = precioPorDia * dias;
            double recargoTipo = costoBase * porcentajeTipo;
            double recargoCategoria = costoBase * porcentajeCategoria;

            // 5. Seguro
            double costoSeguro = 0;
            String tipoSeguro = "Sin seguro";
            double retencion = Seguros.RETENCION_SIN_SEGURO;

            if (rbSeguroRuedas.isSelected()) {
                tipoSeguro = "Seguro de llantas";
                costoSeguro = Seguros.SEGURO_LLANTAS * dias;
                retencion = Seguros.RETENCION_LLANTAS;
            } else if (rbSeguroVidrios.isSelected()) {
                tipoSeguro = "Seguro de vidrios";
                costoSeguro = Seguros.SEGURO_VIDRIOS * dias;
                retencion = Seguros.RETENCION_VIDRIOS;
            } else if (rbSeguroTodoRiesgo.isSelected()) {
                tipoSeguro = "Seguro todo riesgo";
                costoSeguro = Seguros.SEGURO_TODO_RIESGO * dias;
                retencion = Seguros.RETENCION_TODO_RIESGO;
            }

            // 6. Servicios adicionales
            double costoServicios = 0;
            List<String> servicios = new ArrayList<>();
            if (cbGPS.isSelected()) {
                costoServicios += ServiciosAdicionales.GPS * dias;
                servicios.add("GPS");
            }
            if (cbMaletero.isSelected()) {
                costoServicios += ServiciosAdicionales.MALETERO * dias;
                servicios.add("Maletero");
            }
            if (cbSillaBebe.isSelected()) {
                costoServicios += ServiciosAdicionales.SILLA_BEBE * dias;
                servicios.add("Silla para bebé");
            }
            if (cbConductorAdicional.isSelected()) {
                costoServicios += ServiciosAdicionales.CONDUCTOR_ADICIONAL * dias;
                servicios.add("Conductor adicional");
            }

            // 7. Política de tanque
            double recargoTanque = 0;
            String estadoTanque = "Lleno/Lleno";
            if (rbTanqueVacio.isSelected()) {
                recargoTanque = Seguros.TANQUE_VACIO;
                estadoTanque = "Lleno/Vacío";
            }

            double totalAntesTanque = costoBase + recargoTipo + recargoCategoria + costoSeguro + costoServicios;
            double totalConTanque = totalAntesTanque + (totalAntesTanque * recargoTanque);
            double valorRetenido = totalConTanque * retencion;

            // 8. Crear el contrato
            Contrato contrato = new Contrato(
                    fechaInicio,
                    fechaFin,
                    this.vehiculo,
                    this.cliente,
                    tipoSeguro,
                    costoSeguro,
                    servicios,
                    costoServicios,
                    tfSedeRecogida.getText(),
                    tfSedeDevolucion.getText(),
                    estadoTanque
            );
            JsonPersistencia.guardarObjeto(contrato);
        } catch (FechaInvalidaException e) {
            mostrarError(e.getMessage());
        } catch (NumberFormatException e) {
            mostrarError("Error de formato numérico en campos como precio por día.");
        } catch (Exception e) {
            mostrarError("Ocurrió un error inesperado: " + e.getMessage());
        }

    }
    private void mostrarError(String mensaje) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText("Error al generar el contrato");
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    }


