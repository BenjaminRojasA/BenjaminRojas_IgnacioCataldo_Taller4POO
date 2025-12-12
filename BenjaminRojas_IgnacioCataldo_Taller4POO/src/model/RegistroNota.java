//Benjamin Andres Rojas Aguilera - 220860167 - ICCI
//Ignacio Nicolas Cataldo Landeros - 219448082 - ICCI



package model;

public class RegistroNota {
    private String rutEstudiante;
    private String codigoAsignatura;
    private double calificacion;
    private String estado; // Aprobada, Reprobada, Cursando

    public RegistroNota(String rut, String codigo, double nota, String estado) {
        this.rutEstudiante = rut;
        this.codigoAsignatura = codigo;
        this.calificacion = nota;
        this.estado = estado;
    }

    public String obtenerCodigoAsignatura() { return codigoAsignatura; }
    public double obtenerCalificacion() { return calificacion; }
    public String obtenerEstado() { return estado; }
    public String obtenerRut() { return rutEstudiante; }
}
