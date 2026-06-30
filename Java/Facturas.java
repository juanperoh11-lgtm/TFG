package Java;

import java.util.Date;
import java.util.List;

public class Facturas {

    private int id;
    private String numeroFactura;
    private Date fecha;
    private float importeTotal;
    private String imagenOriginal;
    private int idNegocio;
    private int idProveedor;
    private int idMetodoPago;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNumeroFactura() {
        return numeroFactura;
    }

    public void setNumeroFactura(String numeroFactura) {
        this.numeroFactura = numeroFactura;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public float getImporteTotal() {
        return importeTotal;
    }

    public void setImporteTotal(float importeTotal) {
        this.importeTotal = importeTotal;
    }

    public String getImagenOriginal() {
        return imagenOriginal;
    }

    public void setImagenOriginal(String imagenOriginal) {
        this.imagenOriginal = imagenOriginal;
    }

    public int getIdNegocio() {
        return idNegocio;
    }

    public void setIdNegocio(int idNegocio) {
        this.idNegocio = idNegocio;
    }

    public int getIdProveedor() {
        return idProveedor;
    }

    public void setIdProveedor(int idProveedor) {
        this.idProveedor = idProveedor;
    }

    public int getIdMetodoPago() {
        return idMetodoPago;
    }

    public void setIdMetodoPago(int idMetodoPago) {
        this.idMetodoPago = idMetodoPago;
    }

    public void escanear() {

    }

    public void guardar() {

    }

    public void eliminar() {

    }

    public float calcularTotal(List<LineaFactura> lineas) {
        float total = 0;
        for (LineaFactura linea : lineas) {
            total += linea.calcularSubtotal();
        }
        this.importeTotal = total;
        return total;
    }

    // Método privado
    private boolean validarImporte() {
        return this.importeTotal > 0;
    }
}