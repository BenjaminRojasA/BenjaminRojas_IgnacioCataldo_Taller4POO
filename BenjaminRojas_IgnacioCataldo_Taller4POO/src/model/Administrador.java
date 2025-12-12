//Benjamin Andres Rojas Aguilera - 220860167 - ICCI
//Ignacio Nicolas Cataldo Landeros - 219448082 - ICCI



package model;

public class Administrador extends Usuario {
    public Administrador(String nombre, String password) {
        super("ADMIN-SYS", nombre, "admin@sistema.ucn.cl", password);
    }
    @Override
    public String obtenerRolEnSistema() { return "Administrador"; }
}
