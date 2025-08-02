package org.example.sistemarentcar;

import org.example.sistemarentcar.clases.Cliente;

import java.util.List;

public class ClienteServicio {
    public static Cliente buscarPorUsuario(String usuario) {
        List<Cliente> clientes = JsonPersistencia.leerClientes();
        for (Cliente c : clientes) {
            if (c.getNombreCuenta().equalsIgnoreCase(usuario)) return c;
        }
        return null;
    }
}