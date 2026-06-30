package Java;

import java.util.ArrayList;
import java.util.List;

public class MetodoPago {
    private int id;
    private String nombre;
    private String descripcion;

    // Getters y Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    // Métodos
    public static List<MetodoPago> listar() {
        return new ArrayList<>();
    }
}
