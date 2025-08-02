package org.example.sistemarentcar;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import org.example.sistemarentcar.clases.*;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class JsonPersistencia {

    private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    public static void guardarObjeto(Object objeto) {
        if (objeto instanceof Vehiculo v) {
            List<Vehiculo> lista = leerVehiculos();
            lista.add(v);
            escribirLista("vehiculos.json", lista);
        } else if (objeto instanceof Cliente c) {
            List<Cliente> lista = leerClientes();
            lista.add(c);
            escribirLista("clientes.json", lista);
        } else if (objeto instanceof Arrendador a) {
            List<Arrendador> lista = leerArrendadores();
            lista.add(a);
            escribirLista("arrendatarios.json", lista);
        } else if (objeto instanceof Pago p) {
            List<Pago> lista = leerPagos();
            lista.add(p);
            escribirLista("pagos.json", lista);
        } else if (objeto instanceof Contrato contrato) {
            List<Contrato> lista = leerContratos();
            lista.add(contrato);
            escribirLista("contratos.json", lista);
        } else if (objeto instanceof Cuenta cuenta) {
            List<Cuenta> lista = leerCuentas();
            lista.add(cuenta);
            escribirLista("cuentas.json", lista);
        } else {
            System.out.println("Tipo no reconocido para guardar en JSON.");
        }
    }

    public static List<Vehiculo> leerVehiculos() {
        return leerLista("vehiculos.json", new TypeToken<List<Vehiculo>>(){}.getType());
    }

    public static List<Cliente> leerClientes() {
        return leerLista("clientes.json", new TypeToken<List<Cliente>>(){}.getType());
    }

    public static List<Arrendador> leerArrendadores() {
        return leerLista("arrendatarios.json", new TypeToken<List<Arrendador>>(){}.getType());
    }

    public static List<Pago> leerPagos() {
        return leerLista("pagos.json", new TypeToken<List<Pago>>(){}.getType());
    }

    public static List<Contrato> leerContratos() {
        return leerLista("contratos.json", new TypeToken<List<Contrato>>(){}.getType());
    }

    public static List<Cuenta> leerCuentas() {
        return leerLista("cuentas.json", new TypeToken<List<Cuenta>>(){}.getType());
    }

    private static <T> List<T> leerLista(String archivo, Type tipo) {
        try (FileReader reader = new FileReader(archivo)) {
            List<T> lista = gson.fromJson(reader, tipo);
            return (lista != null) ? lista : new ArrayList<>();
        } catch (IOException e) {
            return new ArrayList<>();
        }
    }

    private static void escribirLista(String archivo, Object lista) {
        try (FileWriter writer = new FileWriter(archivo)) {
            gson.toJson(lista, writer);
        } catch (IOException e) {
            System.err.println("Error escribiendo archivo: " + archivo);
            e.printStackTrace();
        }
    }
    public static void actualizarCliente(Cliente clienteActualizado) {
        List<Cliente> clientes = leerClientes();

        for (int i = 0; i < clientes.size(); i++) {
            Cliente c = clientes.get(i);
            if (c.getNombreCuenta().equals(clienteActualizado.getNombreCuenta())) {
                clientes.set(i, clienteActualizado);
                break;
            }
        }

        escribirLista("clientes.json", clientes);
    }
    public static void actualizarContrato(Contrato contratoActualizado) {
        List<Contrato> contratos = leerContratos();

        for (int i = 0; i < contratos.size(); i++) {
            Contrato c = contratos.get(i);
            if (c.getCliente().getNombreCuenta().equals(contratoActualizado.getCliente().getNombreCuenta()) &&
                    c.getVehiculo().getPlaca().equals(contratoActualizado.getVehiculo().getPlaca()) &&
                    c.getFechaInicio().equals(contratoActualizado.getFechaInicio())) {
                contratos.set(i, contratoActualizado);
                break;
            }
        }

        escribirLista("contratos.json", contratos);
    }
}
