package Java;

import java.util.Date;

class Usuario {

    private int id;
    private String nombre;
    private String email;
    private String contrasena;
    private Date fechaRegistro;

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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public void registrar() {
        this.contrasena = encriptarContrasena(this.contrasena);
    }

    public boolean iniciarSesion(String email, String contrasena) {
        return this.email.equals(email)
                && this.contrasena.equals(encriptarContrasena(contrasena));
    }

    public void cerrarSesion() {

    }

    private String encriptarContrasena(String contrasena) {
        return contrasena;
    }

}