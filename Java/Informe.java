package Java;

import java.util.Date;

public class Informe {
    private int id;
    private Date fechaGeneracion;
    private String tipo;
    private int idComparativa;
    private int idNegocio;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Date getFechaGeneracion() {
        return fechaGeneracion;
    }

    public void setFechaGeneracion(Date fechaGeneracion) {
        this.fechaGeneracion = fechaGeneracion;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public int getIdComparativa() {
        return idComparativa;
    }

    public void setIdComparativa(int idComparativa) {
        this.idComparativa = idComparativa;
    }

    public int getIdNegocio() {
        return idNegocio;
    }

    public void setIdNegocio(int idNegocio) {
        this.idNegocio = idNegocio;
    }

    public void generar() {
        this.fechaGeneracion = new Date();
    }

    public void exportar() {

    }
}