package util;

import model.*;

/**
 * Interfaz del patrón Visitor. Define los métodos para procesar cada
 * tipo concreto de certificación de manera distinta.
 */
public interface VisitorCertificacion {
    
    void visitarCertificacionInteligente(CertificacionInteligente certificacion);
    
    void visitarCertificacionCiberseguridad(CertificacionCiberseguridad certificacion);
    
    void visitarCertificacionSoftware(CertificacionSoftware certificacion);
}