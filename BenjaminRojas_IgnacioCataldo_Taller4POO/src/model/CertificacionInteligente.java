//Benjamin Andres Rojas Aguilera - 220860167 - ICCI
//Ignacio Nicolas Cataldo Landeros - 219448082 - ICCI



package model;

import util.VisitorCertificacion;

public class CertificacionInteligente extends Certificacion {

    public CertificacionInteligente() {
        super("CERT-001", 
              "Sistemas Inteligentes", 
              "Especialización en IA, Machine Learning y Redes Neuronales.", 
              138, 
              3);
    }

    @Override
    public void aceptarVisitante(VisitorCertificacion visitante) {
        // Le dice al visitante: "Soy de tipo Inteligente, usa tu método para mí"
        visitante.visitarCertificacionInteligente(this);
    }
}
