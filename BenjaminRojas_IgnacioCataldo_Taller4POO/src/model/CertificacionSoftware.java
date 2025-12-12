//Benjamin Andres Rojas Aguilera - 220860167 - ICCI
//Ignacio Nicolas Cataldo Landeros - 219448082 - ICCI



package model;

import util.VisitorCertificacion;

public class CertificacionSoftware extends Certificacion {

    public CertificacionSoftware() {
        super("CERT-003", 
              "Desarrollo de Software", 
              "Arquitectura, DevOps y Desarrollo Full-Stack.", 
              135, 
              3);
    }

    @Override
    public void aceptarVisitante(VisitorCertificacion visitante) {
        visitante.visitarCertificacionSoftware(this);
    }
}