package Java;

import java.util.Date;

public class Alerta {
    private int id;
    private String mensaje;
    private Date fechaGenerada;
    private boolean leida;
    private int idNegocio;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public Date getFechaGenerada() {
        return fechaGenerada;
    }

    public void setFechaGenerada(Date fechaGenerada) {
        this.fechaGenerada = fechaGenerada;
    }

    public boolean isLeida() {
        return leida;
    }

    public int getIdNegocio() {
        return idNegocio;
    }

    public void setIdNegocio(int idNegocio) {
        this.idNegocio = idNegocio;
    }

    public void generar() {
        this.fechaGenerada = new Date();
        this.leida = false;
    }

    public void marcarLeida() {
        this.leida = true;
    }

   
    private boolean evaluarUmbral(float valorActual, float valorAnterior, float umbral) {
        float variacion = ((valorActual - valorAnterior) / valorAnterior) * 100;
        return Math.abs(variacion) > umbral;
    }
}
