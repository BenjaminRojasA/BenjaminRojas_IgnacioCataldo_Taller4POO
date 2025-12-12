//Benjamin Andres Rojas Aguilera - 220860167 - ICCI
//Ignacio Nicolas Cataldo Landeros - 219448082 - ICCI



package model;

public class Coordinador extends Usuario {
    private String areaDeCoordinacion;

    public Coordinador(String nombre, String password, String area) {
        super("COORD-001", nombre, "coord." + area + "@ucn.cl", password);
        this.areaDeCoordinacion = area;
    }
    @Override
    public String obtenerRolEnSistema() { return "Coordinador"; }
    
    // Getter y Setter
    public String obtenerArea() { return areaDeCoordinacion; }
    public void establecerArea(String area) { this.areaDeCoordinacion = area; }
}