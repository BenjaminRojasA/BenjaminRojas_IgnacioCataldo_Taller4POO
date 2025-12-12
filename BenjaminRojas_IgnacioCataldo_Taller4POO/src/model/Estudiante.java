//Benjamin Andres Rojas Aguilera - 220860167 - ICCI
//Ignacio Nicolas Cataldo Landeros - 219448082 - ICCI



package model;

public class Estudiante extends Usuario {
    private String nombreCarreraEstudiante;
    private int numeroSemestreActualEstudiante;

    public Estudiante(String rut, String nombre, String carrera, int semestre, String correo, String password) {
        super(rut, nombre, correo, password);
        this.nombreCarreraEstudiante = carrera;
        this.numeroSemestreActualEstudiante = semestre;
    }
    
    @Override
    public String obtenerRolEnSistema() { return "Estudiante"; }
    
    // Getters
    public String obtenerCarrera() { return nombreCarreraEstudiante; }
    public int obtenerSemestre() { return numeroSemestreActualEstudiante; }

    // SETTERS (Nuevos para el requerimiento de Modificar)
    public void establecerCarrera(String carrera) { this.nombreCarreraEstudiante = carrera; }
    public void establecerSemestre(int semestre) { this.numeroSemestreActualEstudiante = semestre; }
}