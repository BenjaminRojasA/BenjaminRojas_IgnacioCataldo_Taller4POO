//Benjamin Andres Rojas Aguilera - 220860167 - ICCI
//Ignacio Nicolas Cataldo Landeros - 219448082 - ICCI



package model;

public abstract class Usuario {
    protected String rutUsuario;
    protected String nombreCompletoUsuario;
    protected String correoElectronicoUsuario;
    protected String contraseniaAccesoUsuario;

    public Usuario(String rutUsuario, String nombreCompletoUsuario, String correoElectronicoUsuario, String contraseniaAccesoUsuario) {
        this.rutUsuario = rutUsuario;
        this.nombreCompletoUsuario = nombreCompletoUsuario;
        this.correoElectronicoUsuario = correoElectronicoUsuario;
        this.contraseniaAccesoUsuario = contraseniaAccesoUsuario;
    }

    public String obtenerRutUsuario() { return rutUsuario; }
    public String obtenerNombreCompleto() { return nombreCompletoUsuario; }
    public String obtenerContrasenia() { return contraseniaAccesoUsuario; }
    public String obtenerCorreoElectronico() { return correoElectronicoUsuario; }
    
    // Setters necesarios para el Menú Administrador (Modificar cuentas)
    public void setNombreCompletoUsuario(String nombre) { this.nombreCompletoUsuario = nombre; }
    public void setContraseniaAccesoUsuario(String pass) { this.contraseniaAccesoUsuario = pass; }
    public void setCorreoElectronicoUsuario(String correo) { this.correoElectronicoUsuario = correo; }

    public abstract String obtenerRolEnSistema();
}