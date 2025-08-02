package org.example.sistemarentcar.controladores;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.text.Text;
import org.example.sistemarentcar.clases.Contrato;
import org.example.sistemarentcar.clases.Pago;
import org.example.sistemarentcar.JsonPersistencia;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;

public class RegistrarPagoController {

    @FXML
    private TextField txtMonto;
    @FXML
    private TextField txtTipoTarjeta;
    @FXML
    private TextField txtFranquicia;
    @FXML
    private TextField txtNumeroTarjeta;
    @FXML
    private TextField txtNombreTarjeta;
    @FXML
    private TextField txtMes;
    @FXML
    private TextField txtAnio;
    @FXML
    private TextField txtCVV;
    @FXML
    private TextField txtCuotas;
    @FXML
    private DatePicker datePago;
    @FXML
    private Label lblResultado;
    @FXML
    private Text txtContratoInfo;

    private Contrato contratoPendiente;

    @FXML
    public void initialize() {
        List<Contrato> contratos = JsonPersistencia.leerContratos();

        for (Contrato c : contratos) {
            if (!c.tienePago()) {
                contratoPendiente = c;

                // Mostrar resumen del contrato
                txtContratoInfo.setText("Contrato de " + c.getCliente().getNombreCuenta() +
                        " - Vehículo: " + c.getVehiculo().getPlaca());
                return;
            }
        }

        txtContratoInfo.setText("No hay contratos pendientes por pagar.");
    }

    @FXML
    private void registrarPago() {
        if (contratoPendiente == null) {
            lblResultado.setText("No hay contrato para registrar pago.");
            return;
        }

        try {
            double monto = Double.parseDouble(txtMonto.getText());
            String tipo = txtTipoTarjeta.getText();
            String franquicia = txtFranquicia.getText();
            String numero = txtNumeroTarjeta.getText();
            String nombre = txtNombreTarjeta.getText();
            int mes = Integer.parseInt(txtMes.getText());
            int anio = Integer.parseInt(txtAnio.getText());
            String cvv = txtCVV.getText();
            int cuotas = Integer.parseInt(txtCuotas.getText());

            LocalDate localDate = datePago.getValue();
            Date fechaPago = Date.from(localDate.atStartOfDay(ZoneId.systemDefault()).toInstant());

            Pago nuevoPago = new Pago(fechaPago, monto, tipo, franquicia, numero, nombre, mes, anio, cvv, cuotas);
            contratoPendiente.setPago(nuevoPago);


            JsonPersistencia.actualizarContrato(contratoPendiente);

            lblResultado.setText("Pago registrado correctamente.");
        } catch (Exception e) {
            lblResultado.setText("Error al registrar el pago. Verifica los datos.");
        }
    }
}