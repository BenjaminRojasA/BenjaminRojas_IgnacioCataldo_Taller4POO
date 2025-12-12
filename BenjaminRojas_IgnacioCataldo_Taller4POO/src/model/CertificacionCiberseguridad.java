//Benjamin Andres Rojas Aguilera - 220860167 - ICCI
//Ignacio Nicolas Cataldo Landeros - 219448082 - ICCI



package model;

import util.VisitorCertificacion;

public class CertificacionCiberseguridad extends Certificacion {

    public CertificacionCiberseguridad() {
        super("CERT-002", 
              "Ciberseguridad", 
              "Seguridad informática, criptografía y ethical hacking.", 
              253, 
              5); // Asumido 5 años por defecto ya que el PDF no especifica validez clara aquí
    }

    @Override
    public void aceptarVisitante(VisitorCertificacion visitante) {
        visitante.visitarCertificacionCiberseguridad(this);
    }
}