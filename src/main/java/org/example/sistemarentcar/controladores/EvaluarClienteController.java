package org.example.sistemarentcar.controladores;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.text.Text;
import org.example.sistemarentcar.clases.Cliente;
import org.example.sistemarentcar.JsonPersistencia;

import java.util.List;

public class EvaluarClienteController {

    @FXML private TextField txtEdad;
    @FXML private TextField txtLicencia;
    @FXML private Label lblResultado;

    private Cliente clientePendiente;

    @FXML
    public void initialize() {
        List<Cliente> clientes = JsonPersistencia.leerClientes();

        for (Cliente c : clientes) {
            if ("Pendiente".equalsIgnoreCase(c.getEstadoEvaluacion())) {
                clientePendiente = c;
                txtEdad.setText(String.valueOf(c.getEdad()));
                txtLicencia.setText(c.getLicenciaConduccion());
                lblResultado.setText("Cliente a evaluar: " + c.getNombreCuenta());
                return;
            }
        }

        // Si no hay ninguno pendiente
        lblResultado.setText("No hay clientes pendientes por evaluar.");
    }

    @FXML
    private void btnEvaluarOnAction() {
        if (clientePendiente == null) {
            lblResultado.setText("Sin cliente para evaluar.");
            return;
        }

        try {
            int edad = Integer.parseInt(txtEdad.getText());
            String licencia = txtLicencia.getText();

            clientePendiente.setEdad(edad);
            clientePendiente.setLicenciaConduccion(licencia);

            boolean resultado = edad >= 21 && licencia != null && !licencia.trim().isEmpty();
            clientePendiente.setEstadoEvaluacion(resultado ? "Aprobado" : "Rechazado");

            JsonPersistencia.actualizarCliente(clientePendiente);

            lblResultado.setText("Resultado: " + clientePendiente.getEstadoEvaluacion());
        } catch (NumberFormatException e) {
            lblResultado.setText("Edad inválida.");
        }
    }
}
