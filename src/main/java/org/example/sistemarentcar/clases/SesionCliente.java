package org.example.sistemarentcar.clases;

public class SesionCliente {
    private static String clienteUsuario;

    public static void setClienteUsuario(String usuario) {
        clienteUsuario = usuario;
    }

    public static String getClienteUsuario() {
        return clienteUsuario;
    }

    public static boolean haySesion() {
        return clienteUsuario != null;
    }

    public static void cerrarSesion() {
        clienteUsuario = null;
    }
}