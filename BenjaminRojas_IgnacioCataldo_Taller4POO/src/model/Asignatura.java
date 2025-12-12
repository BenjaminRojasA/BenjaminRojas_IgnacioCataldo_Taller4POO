//Benjamin Andres Rojas Aguilera - 220860167 - ICCI
//Ignacio Nicolas Cataldo Landeros - 219448082 - ICCI



package model;

public class Asignatura {
    private String codigo; // Ej: DCCB-00141
    private String nombre; // Ej: Cálculo I
    private int semestre;  // Ej: 1
    private int creditos;
    private String area;

    public Asignatura(String codigo, String nombre, int semestre, int creditos, String area) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.semestre = semestre;
        this.creditos = creditos;
        this.area = area;
    }

    public String obtenerCodigo() { return codigo; }
    public String obtenerNombre() { return nombre; }
    public int obtenerSemestre() { return semestre; }
    public String obtenerArea() { return area; }
}