//Benjamin Andres Rojas Aguilera - 220860167 - ICCI
//Ignacio Nicolas Cataldo Landeros - 219448082 - ICCI



package model;

import util.VisitorCertificacion;

public abstract class Certificacion {
    
    protected String identificadorCertificacion;
    protected String nombreCertificacion;
    protected String descripcionCertificacion;
    protected int creditosMinimosRequeridos;
    protected int aniosDeValidez;

    public Certificacion(String identificadorCertificacion, String nombreCertificacion, 
                         String descripcionCertificacion, int creditosMinimosRequeridos, int aniosDeValidez) {
        this.identificadorCertificacion = identificadorCertificacion;
        this.nombreCertificacion = nombreCertificacion;
        this.descripcionCertificacion = descripcionCertificacion;
        this.creditosMinimosRequeridos = creditosMinimosRequeridos;
        this.aniosDeValidez = aniosDeValidez;
    }

    // Getters descriptivos
    public String obtenerIdentificador() { return identificadorCertificacion; }
    public String obtenerNombre() { return nombreCertificacion; }
    public String obtenerDescripcion() { return descripcionCertificacion; }
    public int obtenerCreditosRequeridos() { return creditosMinimosRequeridos; }
    public int obtenerAniosValidez() { return aniosDeValidez; }

    // Método abstracto vital para el Patrón Visitor
    public abstract void aceptarVisitante(VisitorCertificacion visitante);
}