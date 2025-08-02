package org.example.sistemarentcar.controladores;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import org.example.sistemarentcar.JsonPersistencia;
import org.example.sistemarentcar.clases.Cliente;

import java.util.List;

public class IniciarSesionController {

    @FXML private TextField tf_usuario;
    @FXML private PasswordField tf_contrasena;
    @FXML private Button btn_iniciar;
    @FXML private Label lbl_estado;

    @FXML
    private void iniciarSesion() {
        String usuarioIngresado = tf_usuario.getText().trim().toLowerCase();
        String contrasenaIngresada = tf_contrasena.getText().trim();

        if (usuarioIngresado.isEmpty() || contrasenaIngresada.isEmpty()) {
            lbl_estado.setText("Por favor llena todos los campos.");
            return;
        }

        try {
            List<Cliente> clientes = JsonPersistencia.leerClientes();

            if (clientes == null || clientes.isEmpty()) {
                lbl_estado.setText("No hay clientes registrados.");
                return;
            }

            for (Cliente cliente : clientes) {
                if (cliente.getNombreCuenta().equalsIgnoreCase(usuarioIngresado) &&
                        cliente.getContrasena().equals(contrasenaIngresada)) {

                    if (!"Aprobado".equalsIgnoreCase(cliente.getEstadoEvaluacion())) {
                        lbl_estado.setText("Tu cuenta aún no ha sido aprobada.");
                        return;
                    }

                    lbl_estado.setText("Inicio de sesión exitoso.");
                    System.out.println(">> Usuario autenticado: " + cliente.getNombreCuenta());

                    abrirVentanaPorRol(cliente.getRol());
                    return;
                }
            }

            lbl_estado.setText("Usuario o contraseña incorrectos.");

        } catch (Exception e) {
            lbl_estado.setText("Error al cargar los datos.");
            e.printStackTrace();
        }
    }

    private void abrirVentanaPorRol(String rol) {
        String rutaFXML = switch (rol.toLowerCase()) {
            case "cliente" -> "/org/example/sistemarentcar/menu_usuario.fxml";
            case "arrendador" -> "/org/example/sistemarentcar/menu_arrendador.fxml";
            case "empleado" -> "/org/example/sistemarentcar/menu_empleador.fxml";
            default -> null;
        };

        if (rutaFXML == null) {
            System.err.println("Rol no válido: " + rol);
            return;
        }

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(rutaFXML));
            Parent root = loader.load();
            Stage stage = new Stage();
            stage.setTitle("Menú - " + rol.toUpperCase());
            stage.setScene(new Scene(root));
            stage.show();


            Stage actual = (Stage) tf_usuario.getScene().getWindow();
            actual.close();

        } catch (Exception e) {
            System.err.println("No se pudo abrir la ventana del rol: " + rol);
            e.printStackTrace();
        }
    }
}
