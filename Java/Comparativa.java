package Java;

import java.util.Date;

public class Comparativa {

    private int id;
    private Date periodoInicio;
    private Date periodoFin;
    private float totalGastos;
    private float totalIngresos;
    private float variacionPorcentaje;
    private int idNegocio;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Date getPeriodoInicio() {
        return periodoInicio;
    }

    public void setPeriodoInicio(Date periodoInicio) {
        this.periodoInicio = periodoInicio;
    }

    public Date getPeriodoFin() {
        return periodoFin;
    }

    public void setPeriodoFin(Date periodoFin) {
        this.periodoFin = periodoFin;
    }

    public float getTotalGastos() {
        return totalGastos;
    }

    public void setTotalGastos(float totalGastos) {
        this.totalGastos = totalGastos;
    }

    public float getTotalIngresos() {
        return totalIngresos;
    }

    public void setTotalIngresos(float totalIngresos) {
        this.totalIngresos = totalIngresos;
    }

    public float getVariacionPorcentaje() {
        return variacionPorcentaje;
    }

    public void setVariacionPorcentaje(float variacionPorcentaje) {
        this.variacionPorcentaje = variacionPorcentaje;
    }

    public int getIdNegocio() {
        return idNegocio;
    }

    public void setIdNegocio(int idNegocio) {
        this.idNegocio = idNegocio;
    }

    public void generar() {
        obtenerDatos();
        calcularVariacion();
    }

    public float calcularVariacion() {
        if (totalGastos == 0)
            return 0;
        this.variacionPorcentaje = ((totalIngresos - totalGastos) / totalGastos) * 100;
        return this.variacionPorcentaje;
    }

    private void obtenerDatos() {

    }
}