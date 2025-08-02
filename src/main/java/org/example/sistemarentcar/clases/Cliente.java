package org.example.sistemarentcar.clases;

public class Cliente extends Cuenta {
    private boolean esPreferencial;
    private String licenciaConduccion;
    private String estadoEvaluacion;

    public Cliente() {
        super();
        this.estadoEvaluacion = "pendiente";
        this.esPreferencial = false;
        this.setRol("cliente");
    }

    public boolean isEsPreferencial() {
        return esPreferencial;
    }

    public void setEsPreferencial(boolean esPreferencial) {
        this.esPreferencial = esPreferencial;
    }

    public String getEstadoEvaluacion() {
        return estadoEvaluacion;
    }

    public void setEstadoEvaluacion(String estadoEvaluacion) {
        this.estadoEvaluacion = estadoEvaluacion;
    }

    public String getLicenciaConduccion() {
        return licenciaConduccion;
    }

    public void setLicenciaConduccion(String licenciaConduccion) {
        this.licenciaConduccion = licenciaConduccion;
    }
}
